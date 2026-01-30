package com.example.compiler.service;

public class Services {
    private final UnitService unitService;
    private final NailMappingService nailMappingService;

    public Services(UnitService unitService, NailMappingService nailMappingService) {
        this.unitService = unitService;
        this.nailMappingService = nailMappingService;
    }

    public UnitService getUnitService() {
        return unitService;
    }

    public NailMappingService getNailMappingService() {
        return nailMappingService;
    }
}
