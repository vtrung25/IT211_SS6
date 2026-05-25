package rikkei.edu.course_catalog.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import rikkei.edu.course_catalog.model.entity.Course;
import rikkei.edu.course_catalog.repository.CourseRepository;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CourseRepository courseRepository;

    private static final List<Course> SAMPLE_COURSES = List.of(
            new Course("Java Spring Boot", "Lập trình REST API với Spring Boot 3", 2_990_000.0),
            new Course("React Frontend", "Xây dựng giao diện web với React 18", 2_500_000.0),
            new Course("MySQL Database", "Thiết kế schema và truy vấn SQL", 1_800_000.0),
            new Course("Docker DevOps", "Container hóa ứng dụng Java", 3_200_000.0),
            new Course("Python Data Science", "Pandas, NumPy và trực quan hóa dữ liệu", 2_750_000.0),
            new Course("Node.js Backend", "API server với Express và MongoDB", 2_400_000.0),
            new Course("Angular Framework", "Ứng dụng SPA với Angular 17", 2_600_000.0),
            new Course("Git & GitHub", "Quản lý mã nguồn, branch và pull request", 990_000.0),
            new Course("UI/UX Design", "Figma, wireframe và prototype", 1_500_000.0),
            new Course("AWS Cloud", "EC2, S3 và triển khai ứng dụng", 3_500_000.0),
            new Course("Kotlin Android", "Phát triển app Android native", 2_850_000.0),
            new Course("TypeScript Advanced", "Generic, utility types và best practices", 2_100_000.0),
            new Course("Vue.js Essentials", "Composition API và Pinia state", 2_350_000.0),
            new Course("Spring Security", "JWT, OAuth2 và phân quyền API", 3_100_000.0),
            new Course("Redis Caching", "Cache layer và session store", 1_650_000.0),
            new Course("Microservices", "Kiến trúc microservice với Spring Cloud", 3_800_000.0),
            new Course("Flutter Mobile", "Ứng dụng đa nền tảng iOS/Android", 2_950_000.0),
            new Course("GraphQL API", "Schema, resolver và Apollo Client", 2_200_000.0),
            new Course("Linux Server", "Quản trị Ubuntu, Nginx và SSL", 1_200_000.0),
            new Course("Postman & API Test", "Kiểm thử REST API và collection", 890_000.0)
    );

    public DataInitializer(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(String... args) {
        for (Course sample : SAMPLE_COURSES) {
            if (!courseRepository.existsByName(sample.getName())) {
                courseRepository.save(sample);
            }
        }
    }
}
