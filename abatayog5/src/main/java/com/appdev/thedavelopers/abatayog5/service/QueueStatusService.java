package com.appdev.thedavelopers.abatayog5.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.appdev.thedavelopers.abatayog5.entity.QueueStatusEntity;
import com.appdev.thedavelopers.abatayog5.repository.QueueStatusRepository;

@Service
public class QueueStatusService {

    private final QueueStatusRepository queueStatusRepository;

    public QueueStatusService(QueueStatusRepository queueStatusRepository) {
        this.queueStatusRepository = queueStatusRepository;
    }

    public QueueStatusEntity saveQueueStatus(QueueStatusEntity queueStatus) {
        return queueStatusRepository.save(queueStatus);
    }

    public List<QueueStatusEntity> getAllQueueStatuses() {
        return queueStatusRepository.findAll();
    }

    public QueueStatusEntity updateQueueStatus(int queue_status_id, QueueStatusEntity newQueueStatusDetails) {
        QueueStatusEntity queueStatus = new QueueStatusEntity();
        try{
            queueStatus = queueStatusRepository.findById(queue_status_id).get();
            queueStatus.setCurrent_serving_number(newQueueStatusDetails.getCurrent_serving_number());
            queueStatus.setLast_assigned_number(newQueueStatusDetails.getLast_assigned_number());
            queueStatus.setTotal_waiting(newQueueStatusDetails.getTotal_waiting());
            queueStatus.setLast_updated(newQueueStatusDetails.getLast_updated());
            queueStatus.setIs_paused(newQueueStatusDetails.isIs_paused());
            queueStatus.setPaused_by_staff_id(newQueueStatusDetails.getPaused_by_staff_id());
        } catch (NoSuchElementException e) {
            throw new NoSuchElementException("QueueStatus with id " + queue_status_id + " does not exist.", e);
        } finally {
            return queueStatusRepository.save(queueStatus);
        }
    }

    public String deleteQueueStatus(int queue_status_id) {
        String msg = "";

        if(queueStatusRepository.findById(queue_status_id) != null){
            queueStatusRepository.deleteById(queue_status_id);
            msg = "QueueStatus with id " + queue_status_id + " has been deleted.";
        }else {
            msg = "QueueStatus with id " + queue_status_id + " does not exist.";
        }
        return msg;
    }

    
}
