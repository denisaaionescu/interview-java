package com.inginerie.software.servlets;

import com.inginerie.software.common.SettingDto;
import com.inginerie.software.ejb.SettingBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

@WebServlet(name = "ViewSettings", value = "/Settings")
public class ViewSettings extends HttpServlet {

    @Inject
    SettingBean settingBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        List<SettingDto> settings = settingBean.getAllSettings();
//        request.setAttribute("settings", settings);

        List<SettingDto> mockSettings = new ArrayList<>();
        mockSettings.add(new SettingDto(1L, "finalDeadline", "2026-06-30"));
        mockSettings.add(new SettingDto(2L, "contactEmail", "support@university.ro"));
        mockSettings.add(new SettingDto(3L, "minGpaRequired", "8.50"));
        mockSettings.add(new SettingDto(4L, "registrationOpen", "true"));
        request.setAttribute("settings", mockSettings);
        request.getRequestDispatcher("/WEB-INF/pages/viewSettings.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Luăm toate numele parametrilor din formular
        Enumeration<String> parameterNames = request.getParameterNames();

        while (parameterNames.hasMoreElements()) {
            String key = parameterNames.nextElement();
            String value = request.getParameter(key);

            // Excludem eventualele butoane sau parametri de control
            if (!key.equals("action")) {
//                settingsBean.updateValueByKey(key, value);
            }
        }

        response.sendRedirect("Settings?success=true");
    }
}
