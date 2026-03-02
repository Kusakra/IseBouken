<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%
    // 模拟从后端获取章节与关卡数据
    Map<String, List<String>> chapters = new LinkedHashMap<>();
    chapters.put("第一章", Arrays.asList("1-1", "1-2", "1-3", "1-4", "1-5"));
    chapters.put("第二章", Arrays.asList("2-1", "2-2", "2-3", "2-4"));
    chapters.put("第三章", Arrays.asList("3-1", "3-2"));
%>

<!DOCTYPE html>

<html>
<head>
    <meta charset="UTF-8">
    <title>异世冒险</title>
    <link rel="stylesheet" href="css/base.css">
    <link rel="stylesheet" href="css/layout.css">
    <link rel="stylesheet" href="css/theme.css">
    <script src="js/setting.js"></script>
    <style>
        /* ========== 特定页面额外样式 ========== */
        .chapter-buttons {
            position: absolute;
            left: 20px;
            top: 80px;
            display: flex;
            flex-direction: column;
            gap: 10px;
        }

        .chapter-buttons button {
            background-color: #4a6fa3;
            color: white;
            border: none;
            padding: 8px 12px;
            cursor: pointer;
            border-radius: 4px;
        }

        .map-area {
            position: absolute;
            top: 50px;
            left: 100px;
            right: 10px;
            bottom: 0;
            margin: auto;
            overflow-x: auto;
            display: flex;
            align-items: center;
            justify-content: flex-start;
            scroll-behavior: smooth;
        }

        .node {
            width: 100px;
            height: 60px;
            background-color: #4a6fa3;
            color: white;
            border-radius: 50%;
            text-align: center;
            line-height: 60px;
            font-size: 18px;
            margin-right: 100px;
            flex-shrink: 0;
            position: relative;
        }

        .node::after {
            content: "";
            position: absolute;
            top: 50%;
            right: -80px;
            width: 80px;
            height: 2px;
            background-color: #4a6fa3;
        }

        .node:last-child::after {
            display: none;
        }


    </style>
</head>

<body>
<div class="game-screen">
    <!-- 顶部信息栏 -->
    <div class="top-bar">
        <div class="top-left">
            <button onclick="window.history.back()">返回</button>
        </div>

        <div class="top-right">
            <button onclick="window.location='main.jsp'">主界面</button>
            <button>设置</button>
        </div>
    </div>
    <!-- 左侧章节按钮 -->
    <div class="chapter-buttons">
        <% for (String chapterName : chapters.keySet()) { %>
        <button onclick="showChapter('<%=chapterName%>')"><%=chapterName%></button>
        <% } %>
    </div>

    <!-- 关卡主区域 -->
    <div id="map" class="map-area">
        <%  // 默认显示第一章
            for (String level : chapters.get("第一章")) {
        %>
        <div class="node"><%= level %></div>
        <% } %>
    </div>

</div>

<script>
    // 切换章节函数（动态更新关卡）
    const chapterData = {
        <% for (Map.Entry<String, List<String>> entry : chapters.entrySet()) { %>
        "<%= entry.getKey() %>": <%= entry.getValue().toString() %>,
        <% } %>
    };

    function showChapter(name) {
        const mapArea = document.getElementById("map");
        mapArea.innerHTML = "";
        chapterData[name].forEach(level => {
            const node = document.createElement("div");
            node.className = "node";
            node.textContent = level;
            mapArea.appendChild(node);
        });
    }
</script>
</body>
</html>
