package com.session10_bai3.service;

import com.session10_bai3.entity.WarehouseKeeper;
import com.session10_bai3.repository.WarehouseKeeperRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WarehouseKeeperService {

    private static final Logger logger = LoggerFactory.getLogger(WarehouseKeeperService.class);

    @Autowired
    private WarehouseKeeperRepository warehouseKeeperRepository;

    public WarehouseKeeper createKeeper(WarehouseKeeper keeper) {
        logger.info("Tao nhan vien kho moi: {}", keeper.getFullName());
        return warehouseKeeperRepository.save(keeper);
    }
}
