package com.wipro.payroll.service;

import java.util.Date;
import java.util.List;

import com.wipro.payroll.bean.PayrollBean;
import com.wipro.payroll.dao.PayrollDAO;
import com.wipro.payroll.util.InvalidInputException;

public class Administrator {

    PayrollDAO dao = new PayrollDAO();

    public String addRecord(PayrollBean payrollBean) {

        try {

            if (payrollBean == null ||
                    payrollBean.getEmployeeName() == null ||
                    payrollBean.getPaymentDate() == null)
                throw new InvalidInputException();

            if (payrollBean.getEmployeeName().length() < 2)
                return "INVALID EMPLOYEE NAME";

            Date d = payrollBean.getPaymentDate();

            if (d == null)
                return "INVALID DATE";

            if (dao.recordExists(
                    payrollBean.getEmployeeName(),
                    payrollBean.getPaymentDate()))
                return "ALREADY EXISTS";

            String id =
                    dao.generateRecordID(
                            payrollBean.getEmployeeName(),
                            payrollBean.getPaymentDate());

            payrollBean.setRecordId(id);

            return dao.createRecord(payrollBean);

        } catch (InvalidInputException e) {

            return "INVALID INPUT";

        } catch (Exception e) {

            e.printStackTrace();

            return "FAIL";
        }

    }

    public PayrollBean viewRecord(String employeeName,
            Date paymentDate) {

        return dao.fetchRecord(employeeName,
                paymentDate);

    }

    public List<PayrollBean> viewAllRecords() {

        return dao.fetchAllRecords();

    }

}