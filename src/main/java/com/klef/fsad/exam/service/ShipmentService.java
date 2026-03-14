package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.repo.ShipmentRepo;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepo repository;

    public Shipment addShipment(Shipment s) {
        return repository.save(s);
    }

    public Shipment updateShipment(Shipment s) {
        return repository.save(s);
    }
}