package rikkei.edu.course_catalog.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import rikkei.edu.course_catalog.exception.BadRequestException;
import rikkei.edu.course_catalog.exception.ResourceNotFoundException;
import rikkei.edu.course_catalog.model.dto.CoursePatchDTO;
import rikkei.edu.course_catalog.model.dto.CourseRequestDTO;
import rikkei.edu.course_catalog.model.dto.CourseResponseDTO;
import rikkei.edu.course_catalog.model.entity.Course;
import rikkei.edu.course_catalog.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final FileStorageService fileStorageService;

    public CourseService(CourseRepository courseRepository, FileStorageService fileStorageService) {
        this.courseRepository = courseRepository;
        this.fileStorageService = fileStorageService;
    }

    @Transactional(readOnly = true)
    public Page<CourseResponseDTO> getAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable).map(this::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public CourseResponseDTO getCourseById(Long id) {
        Course course = findCourseOrThrow(id);
        return toResponseDTO(course);
    }

    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO requestDTO) {
        Course course = new Course();
        course.setName(requestDTO.getName().trim());
        course.setDescription(requestDTO.getDescription());
        course.setPrice(requestDTO.getPrice());
        course.setImageUrl(null);

        Course savedCourse = courseRepository.save(course);
        return toResponseDTO(savedCourse);
    }

    @Transactional
    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO requestDTO) {
        Course course = findCourseOrThrow(id);
        course.setName(requestDTO.getName().trim());
        course.setDescription(requestDTO.getDescription());
        course.setPrice(requestDTO.getPrice());
        Course updatedCourse = courseRepository.save(course);
        return toResponseDTO(updatedCourse);
    }

    @Transactional
    public CourseResponseDTO patchCourse(Long id, CoursePatchDTO patchDTO) {
        Course course = findCourseOrThrow(id);

        boolean hasUpdate = false;

        if (patchDTO.getName() != null) {
            if (patchDTO.getName().trim().isBlank()) {
                throw new BadRequestException("Tên khóa học không được để trống");
            }
            course.setName(patchDTO.getName().trim());
            hasUpdate = true;
        }

        if (patchDTO.getDescription() != null) {
            course.setDescription(patchDTO.getDescription());
            hasUpdate = true;
        }

        if (patchDTO.getPrice() != null) {
            course.setPrice(patchDTO.getPrice());
            hasUpdate = true;
        }

        if (!hasUpdate) {
            throw new BadRequestException("Request PATCH phải có ít nhất một field cần cập nhật");
        }

        Course updatedCourse = courseRepository.save(course);
        return toResponseDTO(updatedCourse);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = findCourseOrThrow(id);
        if (course.getImageUrl() != null) {
            fileStorageService.deleteFileByImageUrl(course.getImageUrl());
        }
        courseRepository.delete(course);
    }

    @Transactional
    public CourseResponseDTO uploadCourseImage(Long id, MultipartFile file) {
        Course course = findCourseOrThrow(id);

        if (course.getImageUrl() != null) {
            fileStorageService.deleteFileByImageUrl(course.getImageUrl());
        }

        String imageUrl = fileStorageService.storeFile(file);
        course.setImageUrl(imageUrl);
        Course updatedCourse = courseRepository.save(course);
        return toResponseDTO(updatedCourse);
    }

    @Transactional
    public void deleteCourseImage(Long id) {
        Course course = findCourseOrThrow(id);
        if (course.getImageUrl() == null || course.getImageUrl().isBlank()) {
            throw new ResourceNotFoundException("Khóa học chưa có ảnh để xóa");
        }

        fileStorageService.deleteFileByImageUrl(course.getImageUrl());
        course.setImageUrl(null);
        courseRepository.save(course);
    }

    private Course findCourseOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khóa học với id = " + id));
    }

    private CourseResponseDTO toResponseDTO(Course course) {
        return new CourseResponseDTO(
                course.getId(),
                course.getName(),
                course.getDescription(),
                course.getPrice(),
                course.getImageUrl()
        );
    }
}
