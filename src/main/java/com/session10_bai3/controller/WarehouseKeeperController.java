package com.session10_bai3.controller;

import com.session10_bai3.entity.WarehouseKeeper;
import com.session10_bai3.service.WarehouseKeeperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/keepers")
public class WarehouseKeeperController {

    @Autowired
    private WarehouseKeeperService warehouseKeeperService;

    @PostMapping
    public ResponseEntity<WarehouseKeeper> createKeeper(@RequestBody WarehouseKeeper keeper) {
        return ResponseEntity.ok(warehouseKeeperService.createKeeper(keeper));
    }
}
