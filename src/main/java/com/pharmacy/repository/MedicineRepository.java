package com.pharmacy.repository;

import com.pharmacy.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    /**
     * Hàm lấy danh sách các loại thuốc đã hết hạn tính đến ngày hiện tại
     */
    public List<Medicine> getExpiredMedicines() {
        Session session = sessionFactory.getCurrentSession();

        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);

        query.setParameter("currentDate", LocalDate.now());

        return query.getResultList();
    }
}