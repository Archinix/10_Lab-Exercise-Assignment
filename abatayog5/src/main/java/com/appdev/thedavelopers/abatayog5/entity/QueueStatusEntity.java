package com.appdev.thedavelopers.abatayog5.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class QueueStatusEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int queue_status_id;

    private int current_serving_number;
    private int last_assigned_number;
    private int total_waiting;
    LocalDateTime last_updated;
    boolean is_paused;
    //FK
    int paused_by_staff_id;

    public QueueStatusEntity() {}

    public QueueStatusEntity(int queue_status_id, int current_serving_number, int last_assigned_number,
            int total_waiting, LocalDateTime last_updated, boolean is_paused, int paused_by_staff_id) {
        this.queue_status_id = queue_status_id;
        this.current_serving_number = current_serving_number;
        this.last_assigned_number = last_assigned_number;
        this.total_waiting = total_waiting;
        this.last_updated = last_updated;
        this.is_paused = is_paused;
        this.paused_by_staff_id = paused_by_staff_id;
    }

    public int getQueue_status_id() {
        return queue_status_id;
    }
    public void setQueue_status_id(int queue_status_id) {
        this.queue_status_id = queue_status_id;
    }

    public int getCurrent_serving_number() {
        return current_serving_number;
    }
    public void setCurrent_serving_number(int current_serving_number) {
        this.current_serving_number = current_serving_number;
    }

    public int getLast_assigned_number() {
        return last_assigned_number;
    }
    public void setLast_assigned_number(int last_assigned_number) {
        this.last_assigned_number = last_assigned_number;
    }

    public int getTotal_waiting() {
        return total_waiting;
    }
    public void setTotal_waiting(int total_waiting) {
        this.total_waiting = total_waiting;
    }

    public LocalDateTime getLast_updated() {
        return last_updated;
    }
    public void setLast_updated(LocalDateTime last_updated) {
        this.last_updated = last_updated;
    }

    public boolean isIs_paused() {
        return is_paused;
    }
    public void setIs_paused(boolean is_paused) {
        this.is_paused = is_paused;
    }

    public int getPaused_by_staff_id() {
        return paused_by_staff_id;
    }
    public void setPaused_by_staff_id(int paused_by_staff_id) {
        this.paused_by_staff_id = paused_by_staff_id;
    }
}


