package ru.namibios.la2_farm_statistic.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Session {
    private List<FarmSession> sessions = new ArrayList<>();
}
