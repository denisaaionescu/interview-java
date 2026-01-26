package com.inginerie.software.servlets;

import com.inginerie.software.common.SettingDto;
import com.inginerie.software.ejb.SettingBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.HttpMethodConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Enumeration;
import java.util.List;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE","STUDENT"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"ADMIN"})})
@WebServlet(name = "ViewSettings", value = "/Settings")
public class ViewSettings extends HttpServlet {

    @Inject
    SettingBean settingBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<SettingDto> settings = settingBean.getAllSettingsFormated();
            request.setAttribute("settings", settings);
            request.getRequestDispatcher("/WEB-INF/pages/viewSettings.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Error loading settings", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Enumeration<String> parameterNames = request.getParameterNames();

            while (parameterNames.hasMoreElements()) {
                String key = parameterNames.nextElement();
                String value = request.getParameter(key);
                settingBean.updateSetting(key, value);
            }
            request.getSession().setAttribute("message", "INFO:Successfully modified the date.");
            response.sendRedirect("Settings");
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Error updating settings", e);
        }
    }
}
