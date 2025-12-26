package com.nimblix.SchoolPEPProject.Repository.specification;

import com.nimblix.SchoolPEPProject.Model.Student;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class StudentSpecification {

    public static Specification<Student> filter(
            String name,
            String studentClass
    ) {
        return (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (StringUtils.hasText(name)) {
                predicates.getExpressions().add(
                        cb.like(
                                cb.lower(root.get("fullName")),
                                "%" + name.toLowerCase() + "%"
                        )
                );
            }

            if (StringUtils.hasText(studentClass)) {
                predicates.getExpressions().add(
                        cb.equal(root.get("studentClass"), studentClass)
                );
            }

            return predicates;
        };
    }
}
