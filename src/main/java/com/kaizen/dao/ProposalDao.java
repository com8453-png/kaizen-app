package com.kaizen.dao;

import com.kaizen.model.Proposal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * proposalsテーブルへのデータアクセスクラス
 */
public class ProposalDao {

    /**
     * 全件取得（一覧表示用）
     */
    public List<Proposal> findAll() throws SQLException {
        List<Proposal> list = new ArrayList<>();
        String sql = "SELECT * FROM proposals ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Proposal p = new Proposal();
                p.setId(rs.getInt("id"));
                p.setProposalNumber(rs.getString("proposal_number"));
                p.setTitle(rs.getString("title"));
                p.setCurrentProblem(rs.getString("current_problem"));
                p.setImprovementPlan(rs.getString("improvement_plan"));
                p.setExpectedEffect(rs.getString("expected_effect"));
                p.setStatus(rs.getString("status"));
                p.setProposerName(rs.getString("proposer_name"));
                p.setDepartment(rs.getString("department"));
                p.setProposalDate(rs.getDate("proposal_date"));
                p.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(p);
            }
        }
        return list;
    }

    /**
     * 1件取得（詳細表示用）
     */
    public Proposal findById(int id) throws SQLException {
        String sql = "SELECT * FROM proposals WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Proposal p = new Proposal();
                    p.setId(rs.getInt("id"));
                    p.setProposalNumber(rs.getString("proposal_number"));
                    p.setTitle(rs.getString("title"));
                    p.setCurrentProblem(rs.getString("current_problem"));
                    p.setImprovementPlan(rs.getString("improvement_plan"));
                    p.setExpectedEffect(rs.getString("expected_effect"));
                    p.setStatus(rs.getString("status"));
                    p.setProposerName(rs.getString("proposer_name"));
                    p.setDepartment(rs.getString("department"));
                    p.setProposalDate(rs.getDate("proposal_date"));
                    p.setCreatedAt(rs.getTimestamp("created_at"));
                    return p;
                }
            }
        }
        return null;
    }

    /**
     * 新規登録
     */
    public void insert(Proposal p) throws SQLException {
        String sql = "INSERT INTO proposals (proposal_number, title, current_problem, improvement_plan, expected_effect, status, proposer_name, department, proposal_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getProposalNumber());
            stmt.setString(2, p.getTitle());
            stmt.setString(3, p.getCurrentProblem());
            stmt.setString(4, p.getImprovementPlan());
            stmt.setString(5, p.getExpectedEffect());
            stmt.setString(6, p.getStatus());
            stmt.setString(7, p.getProposerName());
            stmt.setString(8, p.getDepartment());
            stmt.setDate(9, p.getProposalDate());
            stmt.executeUpdate();
        }
    }

    /**
     * 更新
     */
    public void update(Proposal p) throws SQLException {
        String sql = "UPDATE proposals SET proposal_number=?, title=?, current_problem=?, improvement_plan=?, expected_effect=?, status=?, proposer_name=?, department=?, proposal_date=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getProposalNumber());
            stmt.setString(2, p.getTitle());
            stmt.setString(3, p.getCurrentProblem());
            stmt.setString(4, p.getImprovementPlan());
            stmt.setString(5, p.getExpectedEffect());
            stmt.setString(6, p.getStatus());
            stmt.setString(7, p.getProposerName());
            stmt.setString(8, p.getDepartment());
            stmt.setDate(9, p.getProposalDate());
            stmt.setInt(10, p.getId());
            stmt.executeUpdate();
        }
    }

    /**
     * 削除
     */
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM proposals WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
