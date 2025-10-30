package com.henix_erp.common.tenant;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class TenantEntityListener {

    @PrePersist
    @PreUpdate
    public void setCompanyId(Object entity) {
        if (entity instanceof TenantEntity tenantEntity) {
            tenantEntity.setCompanyId(CompanyContext.getCompanyId());
        }
    }
}
