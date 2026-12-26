package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, NavigableMap<TimeOfDay, List<TrainingSession>>> timetable = new EnumMap<>(DayOfWeek.class);
    private final Map<DayOfWeek, List<TrainingSession>> sessionsByDay = new EnumMap<>(DayOfWeek.class);

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        NavigableMap<TimeOfDay, List<TrainingSession>> sessionsByTime =
                timetable.computeIfAbsent(day, ignored -> new TreeMap<>());

        List<TrainingSession> sessions = new ArrayList<>(sessionsByTime.getOrDefault(time, List.of()));
        sessions.add(trainingSession);
        sessionsByTime.put(time, List.copyOf(sessions));

        sessionsByDay.put(day, sessionsByTime.values().stream()
            .flatMap(List::stream)
            .toList());
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return sessionsByDay.getOrDefault(dayOfWeek, List.of());
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        NavigableMap<TimeOfDay, List<TrainingSession>> sessionsByTime = timetable.get(dayOfWeek);
        if (sessionsByTime == null) {
            return List.of();
        }
        return sessionsByTime.getOrDefault(timeOfDay, List.of());
    }
}
