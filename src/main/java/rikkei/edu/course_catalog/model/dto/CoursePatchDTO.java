package rikkei.edu.course_catalog.model.dto;

import jakarta.validation.constraints.DecimalMin;

public class CoursePatchDTO {

    private String name;
    private String description;

    @DecimalMin(value = "0.0", inclusive = false, message = "Giá khóa học phải lớn hơn 0")
    private Double price;

    public CoursePatchDTO() {
    }

    public CoursePatchDTO(String name, String description, Double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
