package com.cricket.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.cricket.commons.AuditableEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Builder
@Entity
@Table(name = "grounds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ground extends AuditableEntity {

    private String name;

    private String city;

    @Enumerated(EnumType.STRING)
    private Country country;
}
