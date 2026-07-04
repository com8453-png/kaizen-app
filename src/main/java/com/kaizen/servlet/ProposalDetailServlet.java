package com.kaizen.servlet;

import com.kaizen.dao.ProposalDao;
import com.kaizen.model.Proposal;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * 改善提案詳細表示サーブレット
 * URLパラメーターのidで1件取得して表示する
 */
@WebServlet("/proposals/detail")
public class ProposalDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // URLパラメーターからidを取得
        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);

        try {
            Proposal proposal = new ProposalDao().findById(id);

            if (proposal == null) {
                // 該当データがない場合は一覧に戻す
                response.sendRedirect(request.getContextPath() + "/proposals");
                return;
            }

            // JSPに渡す
            request.setAttribute("proposal", proposal);
            request.getRequestDispatcher("/WEB-INF/jsp/detail.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("データベースエラー", e);
        }
    }
}
