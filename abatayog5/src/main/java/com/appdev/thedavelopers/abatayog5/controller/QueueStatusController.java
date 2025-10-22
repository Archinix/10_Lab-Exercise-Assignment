package com.appdev.thedavelopers.abatayog5.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.appdev.thedavelopers.abatayog5.entity.QueueStatusEntity;
import com.appdev.thedavelopers.abatayog5.service.QueueStatusService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/queue-status")
public class QueueStatusController {

    @Autowired
    private QueueStatusService queueStatusService;

    public QueueStatusController(QueueStatusService queueStatusService) {
        this.queueStatusService = queueStatusService;
    }

    @PostMapping("/addQueue")
    public QueueStatusEntity addQueue(@RequestBody QueueStatusEntity entity) {
        return queueStatusService.saveQueueStatus(entity);
    }
    @GetMapping("/getAllQueues")
    public List<QueueStatusEntity> getAllQueueStatuses() {
        return queueStatusService.getAllQueueStatuses();
    }
    @PutMapping("/updateQueue")
    public QueueStatusEntity updateQueueStatus(@RequestParam int queue_status_id, @RequestBody QueueStatusEntity newQueueStatusDetails) {
        return queueStatusService.updateQueueStatus(queue_status_id, newQueueStatusDetails);
    }
    @DeleteMapping("/deleteQueue/{queue_status_id}")
    public String deleteQueueStatus(@PathVariable int queue_status_id) {
        return queueStatusService.deleteQueueStatus(queue_status_id);
    }
}
