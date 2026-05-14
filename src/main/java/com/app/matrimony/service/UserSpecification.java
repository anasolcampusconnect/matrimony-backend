package com.app.matrimony.service;

import com.app.matrimony.dto.ProfileFilterRequestDto;
import com.app.matrimony.entity.MatrimonyUser;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UserSpecification {

    public static Specification<MatrimonyUser> filterProfiles(
            ProfileFilterRequestDto request
    ) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates =
                    new ArrayList<>();

            // Gender
            if (request.getGender() != null) {

                predicates.add(
                        criteriaBuilder.equal(
                                root.get("gender"),
                                request.getGender()
                        )
                );
            }

            // Marital Status
            if (request.getMaritalStatus() != null) {

                predicates.add(
                        criteriaBuilder.equal(
                                root.get("maritalStatus"),
                                request.getMaritalStatus()
                        )
                );
            }

            // Age Filter
            if (request.getAgeFrom() != null
                    && request.getAgeTo() != null) {

                int currentYear =
                        LocalDate.now().getYear();

                int birthYearTo =
                        currentYear - request.getAgeFrom();

                int birthYearFrom =
                        currentYear - request.getAgeTo();

                predicates.add(
                        criteriaBuilder.between(
                                root.get("birthYear"),
                                birthYearFrom,
                                birthYearTo
                        )
                );
            }

            // Education
            if (request.getEducation() != null
                    && !request.getEducation().isBlank()) {

                predicates.add(
                        criteriaBuilder.like(
                                criteriaBuilder.lower(
                                        root.get("education")
                                ),
                                "%" + request
                                        .getEducation()
                                        .toLowerCase() + "%"
                        )
                );
            }

            // Country
            if (request.getCountry() != null
                    && !request.getCountry().isBlank()) {

                predicates.add(
                        criteriaBuilder.equal(
                                root.get("country"),
                                request.getCountry()
                        )
                );
            }

            // State
            if (request.getState() != null
                    && !request.getState().isBlank()) {

                predicates.add(
                        criteriaBuilder.equal(
                                root.get("state"),
                                request.getState()
                        )
                );
            }

            // District
            if (request.getDistrict() != null
                    && !request.getDistrict().isBlank()) {

                predicates.add(
                        criteriaBuilder.equal(
                                root.get("district"),
                                request.getDistrict()
                        )
                );
            }

            return criteriaBuilder.and(
                    predicates.toArray(new Predicate[0])
            );
        };
    }
}