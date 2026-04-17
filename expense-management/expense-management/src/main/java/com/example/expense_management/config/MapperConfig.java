package com.example.expense_management.config;

import com.example.expense_management.entity.Expense;
import com.example.expense_management.dto.ExpenseRequestDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.Converter;
import org.modelmapper.spi.MappingContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration

public class MapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Converter from String to LocalDate
        Converter<String, LocalDate> stringToLocalDate = new Converter<String, LocalDate>() {
            @Override
            public LocalDate convert(MappingContext<String, LocalDate> context) {
                String source = context.getSource();
                return (source == null || source.isEmpty()) ? null : LocalDate.parse(source);
            }
        };

        modelMapper.typeMap(ExpenseRequestDto.class, Expense.class)
                .addMappings(mapper -> mapper.using(stringToLocalDate).map(ExpenseRequestDto::getDate, Expense::setDate));

        return modelMapper;
    }
}
