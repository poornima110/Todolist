package com.example.todolist;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;


    @Entity
    public class Task {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private LocalDateTime dueDateTime;

        @NotBlank(message = "Title is required")
        private String title;

        private boolean completed = false;

        public Task() {
        }

        public Long getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }
        public LocalDateTime getDueDateTime() {
            return dueDateTime;
        }

        public void setDueDateTime(LocalDateTime dueDateTime) {
            this.dueDateTime = dueDateTime;
        }
    }


