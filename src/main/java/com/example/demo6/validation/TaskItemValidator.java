package com.example.demo6.validation;

import com.example.demo6.model.TaskItem;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.time.LocalDate;

@Component
public class TaskItemValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return TaskItem.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        TaskItem task = (TaskItem) target;

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "title", "NotEmpty.taskItem.title", "Không được để trống");
        if (task.getTitle() != null && task.getTitle().trim().length() > 0 && task.getTitle().trim().length() < 5) {
            errors.rejectValue("title", "Size.taskItem.title", "Độ dài tối thiểu 5 kí tự");
        }

        if (task.getDeadline() == null) {
            errors.rejectValue("deadline", "NotNull.taskItem.deadline", "Bắt buộc nhập");
        } else if (!task.getDeadline().isAfter(LocalDate.now())) {
            errors.rejectValue("deadline", "Future.taskItem.deadline", "Deadline phải là 1 ngày ở tương lai");
        }

        if (task.getPriority() == null || !task.getPriority().matches("^(HIGH|MEDIUM|LOW)$")) {
            errors.rejectValue("priority", "Pattern.taskItem.priority", "Chỉ được nhận một trong ba giá trị HIGH, MEDIUM, or LOW");
        }
    }
}