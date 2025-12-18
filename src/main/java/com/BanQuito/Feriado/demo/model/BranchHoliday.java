package com.BanQuito.Feriado.demo.model;

import java.time.LocalDate;
import java.util.Objects;

import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BranchHoliday {

    @Field("date")
    private LocalDate date;

    @Field("name")
    private String name;

    public BranchHoliday() {
    }

    public BranchHoliday(LocalDate date) {
        this.date = date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BranchHoliday that = (BranchHoliday) o;
        return Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date);
    }

    @Override
    public String toString() {
        return "BranchHoliday{" +
                "date=" + date +
                ", name='" + name + '\'' +
                '}';
    }
}
