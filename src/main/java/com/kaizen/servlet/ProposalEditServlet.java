package com.kaizen.servlet;

import com.kaizen.dao.ProposalDao;
import com.kaizen.model.Proposal;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

/**
 * 編集サーブレット
 * GET  → 編集フォームを表示（既存データを初期値としてセット）
 * POST → 更新データをDBに保存
 */
@WebServlet("/proposals/edit")
public class ProposalEditServlet extends HttpServlet {

    // GETリクエスト：編集フォームを表示
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);

        try {
            Proposal proposal = new ProposalDao().findById(id);

            if (proposal == null) {
                response.sendRedirect(request.getContextPath() + "/proposals");
                return;
            }

            request.setAttribute("proposal", proposal);
            request.getRequestDispatcher("/WEB-INF/jsp/edit.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("データベースエラー", e);
        }
    }

    // POSTリクエスト：更新データを保存
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Proposal p = new Proposal();
        p.setId(Integer.parseInt(request.getParameter("id")));
        p.setProposalNumber(request.getParameter("proposalNumber"));
        p.setTitle(request.getParameter("title"));
        p.setCurrentProblem(request.getParameter("currentProblem"));
        p.setImprovementPlan(request.getParameter("improvementPlan"));
        p.setExpectedEffect(request.getParameter("expectedEffect"));
        p.setStatus(request.getParameter("status"));
        p.setProposerName(request.getParameter("proposerName"));
        p.setDepartment(request.getParameter("department"));

        String dateStr = request.getParameter("proposalDate");
        if (dateStr != null && !dateStr.isEmpty()) {
            p.setProposalDate(Date.valueOf(dateStr));
        }

        try {
            new ProposalDao().update(p);
            // 更新後は詳細画面にリダイレクト（別URLへ転送）
            response.sendRedirect(request.getContextPath() + "/proposals/detail?id=" + p.getId());
        } catch (SQLException e) {
            throw new ServletException("更新エラー", e);
        }
    }
}
