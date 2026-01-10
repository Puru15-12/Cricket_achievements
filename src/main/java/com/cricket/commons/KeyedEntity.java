package com.cricket.commons;

import io.azam.ulidj.MonotonicULID;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@MappedSuperclass
@Data
@EqualsAndHashCode
@ToString
public class KeyedEntity implements Serializable {

    private static final MonotonicULID monotonicULID = new MonotonicULID();

    @Id
    private String id = monotonicULID.generate();
}
