package com.kaizen.servlet;

import com.kaizen.dao.ProposalDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * 削除サーブレット
 * POST → 指定IDのデータをDBから削除して一覧にリダイレクト（転送）
 */
@WebServlet("/proposals/delete")
public class ProposalDeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 削除対象のIDを取得
        int id = Integer.parseInt(request.getParameter("id"));

        try {
            new ProposalDao().delete(id);
            // 削除後は一覧画面にリダイレクト（別URLへ転送）
            response.sendRedirect(request.getContextPath() + "/proposals");
        } catch (SQLException e) {
            throw new ServletException("削除エラー", e);
        }
    }
}
