package com.henix_erp.common.tenant;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;

@Component
public class HibernateCompanyFilterEnabler {

    @PersistenceContext
    private EntityManager entityManager;

    @PostConstruct
    @Transactional
    public void init() {
        Session session = entityManager.unwrap(Session.class);
        Long companyId = CompanyContext.getCompanyId();
        if (companyId != null) {
            session.enableFilter("companyFilter").setParameter("companyId", companyId);
        }
    }
}
