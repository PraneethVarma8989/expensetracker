package com.praneeth.expensetracker.mapper;

import com.praneeth.expensetracker.dto.ExpenseDto;
import com.praneeth.expensetracker.entity.Expense;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    Expense toEntity(ExpenseDto expenseDto);
    ExpenseDto toDto(Expense expense);
}
