package ra.demo.user_register.model.dto;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CandidateCreateDTO {
    @NotBlank(message = "Tên không được để trống")
    @Size (min = 5, max = 50,message = "Tên phải dài từ 5 đến 50 kí tự")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @Min(value = 18, message = "Ứng viên phải từ 18 tuổi trở lên")
    private Integer age;

    @Min(value = 0,message = "Kinh nghiệm không được âm")
    private Integer yearsOfExperience;

    public CandidateCreateDTO() {
    }

    public CandidateCreateDTO(String fullName, String email, Integer age, Integer yearsOfExperience) {
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Integer yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }
}
