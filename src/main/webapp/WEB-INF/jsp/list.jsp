<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>改善提案管理システム</title>
  <style>
    * { box-sizing: border-box; margin: 0; padding: 0; }
    body { font-family: 'Noto Sans JP', sans-serif; background: #f5f5f5; color: #333; }
    header {
      background: #1a3a5c;
      color: white;
      padding: 16px 32px;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    header h1 { font-size: 20px; font-weight: 500; }
    .btn {
      display: inline-block;
      padding: 8px 18px;
      border-radius: 4px;
      text-decoration: none;
      font-size: 14px;
      cursor: pointer;
      border: none;
    }
    .btn-primary { background: #2196F3; color: white; }
    .btn-primary:hover { background: #1976D2; }
    .btn-detail { background: #4CAF50; color: white; font-size: 12px; padding: 4px 10px; }
    .container { max-width: 1100px; margin: 24px auto; padding: 0 16px; }
    .card {
      background: white;
      border-radius: 6px;
      box-shadow: 0 1px 4px rgba(0,0,0,0.1);
      padding: 24px;
    }
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 16px;
    }
    .card-header h2 { font-size: 18px; font-weight: 500; }
    table { width: 100%; border-collapse: collapse; font-size: 14px; }
    th {
      background: #f0f4f8;
      padding: 10px 12px;
      text-align: left;
      border-bottom: 2px solid #ddd;
      font-weight: 500;
    }
    td { padding: 10px 12px; border-bottom: 1px solid #eee; vertical-align: middle; }
    tr:hover td { background: #f9f9f9; }
    .status {
      display: inline-block;
      padding: 3px 10px;
      border-radius: 12px;
      font-size: 12px;
      font-weight: 500;
    }
    .status-未対応 { background: #ffebee; color: #c62828; }
    .status-検討中 { background: #fff8e1; color: #f57f17; }
    .status-採用   { background: #e8f5e9; color: #2e7d32; }
    .status-却下   { background: #f3f3f3; color: #757575; }
    .empty { text-align: center; padding: 40px; color: #999; }
  </style>
</head>
<body>

<header>
  <h1>🔧 改善提案管理システム</h1>
  <a href="${pageContext.request.contextPath}/proposals/new" class="btn btn-primary">＋ 新規提案</a>
</header>

<div class="container">
  <div class="card">
    <div class="card-header">
      <h2>提案一覧</h2>
      <span>全 ${proposals.size()} 件</span>
    </div>

    <table>
      <thead>
        <tr>
          <th>提案番号</th>
          <th>タイトル</th>
          <th>提案者</th>
          <th>部署</th>
          <th>提案日</th>
          <th>ステータス</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <c:choose>
          <c:when test="${empty proposals}">
            <tr>
              <td colspan="7" class="empty">提案データがありません。新規提案を登録してください。</td>
            </tr>
          </c:when>
          <c:otherwise>
            <c:forEach var="p" items="${proposals}">
              <tr>
                <td>${p.proposalNumber}</td>
                <td>${p.title}</td>
                <td>${p.proposerName}</td>
                <td>${p.department}</td>
                <td>${p.proposalDate}</td>
                <td>
                  <span class="status status-${p.status}">${p.status}</span>
                </td>
                <td>
                  <a href="${pageContext.request.contextPath}/proposals/detail?id=${p.id}" class="btn btn-detail">詳細</a>
                </td>
              </tr>
            </c:forEach>
          </c:otherwise>
        </c:choose>
      </tbody>
    </table>
  </div>
</div>

</body>
</html>
