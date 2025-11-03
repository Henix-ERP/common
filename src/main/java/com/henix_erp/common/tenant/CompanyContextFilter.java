package com.henix_erp.common.tenant;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.io.IOException;

@Component
public class CompanyContextFilter extends HttpFilter {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        try {
            String header = request.getHeader("X-Company-Id");
            if (header != null) {
                Long companyId = Long.parseLong(header);
                CompanyContext.setCompanyId(companyId);

                // Enable Hibernate filter for this request
                Session session = entityManager.unwrap(Session.class);
                session.enableFilter("companyFilter").setParameter("companyId", companyId);
            }

            chain.doFilter(request, response);
        } finally {
             CompanyContext.clear();
        }
    }
}

