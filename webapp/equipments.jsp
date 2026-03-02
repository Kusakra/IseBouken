<%
  // 重定向至登录
  User user = (User)session.getAttribute("user");
  if (user == null) {
    response.sendRedirect("login.jsp");
    return;
  }
%>

<%@ page import="com.kusakra.game.isebouken.model.User" %>
<%@ page import="com.kusakra.game.isebouken.model.Equipment" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html>
<head>
  <meta charset="UTF-8">
  <title>异世冒险</title>
  <link rel="stylesheet" href="css/base.css">
  <link rel="stylesheet" href="css/layout.css">
  <link rel="stylesheet" href="css/theme.css">
  <link rel="stylesheet" href="css/element.css">
  <link rel="stylesheet" href="css/equipments.css">
  <script src="js/setting.js"></script>
  <script src="js/popup.js"></script>
  <style>
    .game-screen {
      max-height: 1080px;
      background-image: url('images/bkg_equipments.png');
      background-size: contain;
      background-repeat: no-repeat;
      background-position: center;
    }
  </style>
</head>
<body>
<script>
  function changeStyle(id, rarity) {
    switch (rarity) {
      case 'Rare': document.getElementById(id).classList.add('rare'); break;
      case 'Precious': document.getElementById(id).classList.add('precious'); break;
      case 'Epic': document.getElementById(id).classList.add('epic'); break;
      case 'Legendary': document.getElementById(id).classList.add('legendary'); break;
    }
  }
</script>

<div class="game-screen">
  <!-- 顶部栏 -->
  <div class="top-bar">
    <div class="top-left">
      <button onclick="window.history.back()">返回</button>
    </div>
    <div class="top-right">
      <%--<button>排序</button>--%>
      <button onclick="window.location='main.jsp'">主界面</button>
      <%--<button>设置</button>--%>
    </div>
  </div>

  <!-- 动态装备展示 -->
  <div class="equipment-grid">
    <%
      List<Equipment> equips = ((User) session.getAttribute("user")).getEquipments();
      for (int i=0; i<equips.size(); i++) {
        String name = equips.get(i).getName();
        int lv = equips.get(i).getLevel();
        String img = "images/equips/" + equips.get(i).getId() + ".png";
    %>
    <div id="<%= equips.get(i).getEid() %>" class="equipment-item" onclick="gotoDetail('<%= equips.get(i).getEid() %>')">
      <img src="<%= img %>" alt="装备图片">
      <div class="equipment-name">Lv.<%= lv %> <%= name %></div>
    </div>
    <script>
      changeStyle('<%= equips.get(i).getEid() %>', '<%= equips.get(i).getRarity() %>');
    </script>
    <%
      }
    %>
  </div>

</div>

<script>
  function gotoDetail(eid) {
    window.location.href = "Equip?eid=" + eid;
  }

  function adjustPane(){
    const equipGrid = document.querySelector('.equipment-grid');
    const w = equipGrid.clientWidth;
    const num = Math.floor(w/180);

    if(w >= 1080) {
      equipGrid.style.gridTemplateColumns = "repeat(" + num + ", 1fr)";
    }
    else {
      equipGrid.style.gridTemplateColumns = "repeat(5, 1fr)";
    }
  }
  // 加载完成后执行
  window.addEventListener("load", adjustPane);
  // 调整窗口执行
  window.addEventListener('resize',adjustPane);
  // 重新加载
  window.addEventListener("pageshow", function (e) {
    if (e.persisted) {
      location.reload();
    }
  });
</script>
</body>
</html>

