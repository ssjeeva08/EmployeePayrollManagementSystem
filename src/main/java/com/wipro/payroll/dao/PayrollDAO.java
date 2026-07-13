package com.wipro.payroll.dao;

import java.sql.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.payroll.bean.PayrollBean;
import com.wipro.payroll.util.DBUtil;

public class PayrollDAO {

    public String createRecord(PayrollBean payrollBean) {

        String result = "FAIL";

        try {

            Connection con = DBUtil.getDBConnection();

            String sql = "insert into payroll_tb values(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, payrollBean.getRecordId());
            ps.setString(2, payrollBean.getEmployeeName());
            ps.setString(3, payrollBean.getDesignation());

            java.sql.Date dt =
                new java.sql.Date(payrollBean.getPaymentDate().getTime());

            ps.setDate(4, dt);

            ps.setInt(5, payrollBean.getSalary());
            ps.setString(6, payrollBean.getDepartment());
            ps.setString(7, payrollBean.getRemarks());

            int x = ps.executeUpdate();

            if (x > 0)
                result = payrollBean.getRecordId();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public PayrollBean fetchRecord(String employeeName,
            java.util.Date paymentDate) {

        PayrollBean bean = null;

        try {

            Connection con = DBUtil.getDBConnection();

            String sql =
                    "select * from payroll_tb where employeename=? and payment_date=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, employeeName);

            java.sql.Date dt =
                new java.sql.Date(paymentDate.getTime());

            ps.setDate(2, dt);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                bean = new PayrollBean();

                bean.setRecordId(rs.getString(1));
                bean.setEmployeeName(rs.getString(2));
                bean.setDesignation(rs.getString(3));
                bean.setPaymentDate(rs.getDate(4));
                bean.setSalary(rs.getInt(5));
                bean.setDepartment(rs.getString(6));
                bean.setRemarks(rs.getString(7));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    public String generateRecordID(String employeeName,
            java.util.Date paymentDate) {

        String id = "";

        try {

            Connection con = DBUtil.getDBConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("select payroll_seq.nextval from dual");

            int seq = 0;

            if (rs.next())
                seq = rs.getInt(1);

            DateFormat df =
                    new SimpleDateFormat("yyyyMMdd");

            String date = df.format(paymentDate);

            String emp =
                    employeeName.substring(0,2).toUpperCase();

            id = date + emp + String.format("%02d", seq);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return id;
    }

    public boolean recordExists(String employeeName,
            java.util.Date paymentDate) {

        boolean flag = false;

        try {

            Connection con = DBUtil.getDBConnection();

            String sql =
            "select * from payroll_tb where employeename=? and payment_date=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, employeeName);

            java.sql.Date dt =
                    new java.sql.Date(paymentDate.getTime());

            ps.setDate(2, dt);

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                flag = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }

    public List<PayrollBean> fetchAllRecords() {

        List<PayrollBean> list =
                new ArrayList<PayrollBean>();

        try {

            Connection con = DBUtil.getDBConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("select * from payroll_tb");

            while (rs.next()) {

                PayrollBean bean = new PayrollBean();

                bean.setRecordId(rs.getString(1));
                bean.setEmployeeName(rs.getString(2));
                bean.setDesignation(rs.getString(3));
                bean.setPaymentDate(rs.getDate(4));
                bean.setSalary(rs.getInt(5));
                bean.setDepartment(rs.getString(6));
                bean.setRemarks(rs.getString(7));

                list.add(bean);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}