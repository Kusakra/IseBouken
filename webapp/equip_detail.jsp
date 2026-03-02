<%
  // 重定向至装备列表
  String eid = request.getParameter("eid");
  if (eid == null || eid.isEmpty()) {
    response.sendRedirect("equipments.jsp");
    return;
  }
%>


<%@ page import="com.kusakra.game.isebouken.model.Equipment" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <meta charset="UTF-8">
  <title>异世冒险</title>
  <link rel="stylesheet" href="css/base.css">
  <link rel="stylesheet" href="css/layout.css">
  <link rel="stylesheet" href="css/theme.css">
  <link rel="stylesheet" href="css/element.css">
  <link rel="stylesheet" href="css/equip_detail.css"></link>
  <script src="js/setting.js"></script>
  <script src="js/popup.js"></script>
  <script src="js/equip_detail.js"></script>
</head>
<body>
<div class="game-screen">
  <!-- 顶部栏 -->
  <div class="top-bar">
    <div class="top-left">
      <button onclick="window.history.back()">返回</button>
    </div>
    <div class="top-right">
      <button onclick="window.location='main.jsp'">主界面</button>
      <%--<button>设置</button>--%>
    </div>
  </div>

  <!-- 主体 -->
  <div class="content">
    <%-- 升级栏 --%>
    <div class="upgrade-box">
      <div class="upgrade-piece">
        <div class="upgrade-item">
          <div class="upgrade-button" onclick="changeMatNum('mtA', -1)">-</div>
          <img class="upgrade-img" src="images/mtA.png" alt="材料A">
          <div class="upgrade-button" onclick="changeMatNum('mtA', 1)">+</div>
        </div>
        <div class="upgrade-num">
          <div id="mtA"></div>
          /${sessionScope.user.item.materialA}
        </div>
      </div>

      <div class="upgrade-piece">
        <div class="upgrade-item">
          <div class="upgrade-button" onclick="changeMatNum('mtB', -1)">-</div>
          <img class="upgrade-img" src="images/mtB.png" alt="材料B">
          <div class="upgrade-button" onclick="changeMatNum('mtB', 1)">+</div>
        </div>
        <div class="upgrade-num">
          <div id="mtB"></div>
          /${sessionScope.user.item.materialB}
        </div>
      </div>

      <div class="upgrade-piece">
        <div class="upgrade-item">
          <div class="upgrade-button" onclick="changeMatNum('mtC', -1)">-</div>
          <img class="upgrade-img" src="images/mtC.png" alt="材料C">
          <div class="upgrade-button" onclick="changeMatNum('mtC', 1)">+</div>
        </div>
        <div class="upgrade-num">
          <div id="mtC"></div>
          /${sessionScope.user.item.materialC}
        </div>
      </div>
      <div class="upgrade-close" onclick="hideUpgradeBox()">关闭升级框</div>
    </div>

    <!-- 左侧装备展示 -->
    <div class="equip-image-box">
      <img src="images/equips/${requestScope.equip.id}.png" alt="装备图片">
    </div>

    <div class="info-box">
      <!-- 等级信息 -->
      <div class="level-box">
        <div class="level-row">名称：${requestScope.equip.name}</div>
        <div class="level-row">类型：${requestScope.equip.type}</div>
        <div class="level-row">描述：${requestScope.equip.description}</div>
        <div class="level-row">
          <div class="info-fixed">
            等级：${requestScope.equip.level}
          </div>
          <div class="info-lv">-><div id="level">0</div></div>
        </div>
        <div class="level-row">
          <div class="info-fixed">经验：
            <div id="preExp">${requestScope.equip.exp}</div>/<div id="preNextExp">${requestScope.nextExp}</div>
          </div>
          <div class="info-lv">-><div id="exp">0</div>/<div id="nextExp">0</div></div>
        </div>

        <div id="level-bar" class="level-bar">
          <div id="level-bar-fill" class="level-bar-fill"></div>
        </div>

        <button class="upgrade" onclick="showUpgradeBox()">
          升级
        </button>
      </div>

      <!-- 状态信息 -->
      <div class="info-block">
        <div class="info-title ${requestScope.equip.rarity}">${requestScope.equip.rarity}</div>
        <div class="info-text">
          <%
            Equipment equip = (Equipment) request.getAttribute("equip");
            if (equip.getWa() != null) {%>
              <div class="info-entry">
                <div class="info-fixed>">攻击：<%= equip.getWa().getAtk() %></div>
                <div class="info-lv">-><div id="atk">0</div></div>
              </div>
              <div class="info-entry">
                <div class="info-fixed">命中：<%= equip.getWa().getAcc() %></div>
                <div class="info-lv">-><div id="acc">0</div></div>
              </div>
              <div class="info-entry">
                <div class="info-fixed">暴击：<%= equip.getWa().getCr() %></div>
                <div class="info-lv">-><div id="cr">0</div></div>
              </div>
              <div class="info-entry">
                <div class="info-fixed">暴击伤害比例：<%= equip.getWa().getCdr() %></div>
                <div class="info-lv">-><div id="cdr">0</div></div>
              </div>
            <%
            }
            // 防具类
            else if (equip.getAa() != null) {%>
          <div class="info-entry">
            <div class="info-fixed">生命：<%= equip.getAa().getHp() %></div>
            <div class="info-lv">-><div id="hp">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">防御：<%= equip.getAa().getDef() %></div>
            <div class="info-lv">-><div id="def">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">物理抗性：<%= equip.getAa().getPr() %></div>
            <div class="info-lv">-><div id="pr">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">法术抗性：<%= equip.getAa().getMr() %></div>
            <div class="info-lv">-><div id="mr">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">火焰抗性：<%= equip.getAa().getFr() %></div>
            <div class="info-lv">-><div id="fr">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">闪避：<%= equip.getAa().getEva() %></div>
            <div class="info-lv">-><div id="eva">0</div></div>
          </div>
            <%
            }
            // 饰品类
            else if (equip.getOa() != null) {
            %>
          <div class="info-entry">
            <div class="info-fixed">生命：<%= equip.getOa().getHp() %></div>
            <div class="info-lv">-><div id="o_hp">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">闪避：<%= equip.getOa().getEva() %></div>
            <div class="info-lv">-><div id="o_eva">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">暴击：<%= equip.getOa().getCr() %></div>
            <div class="info-lv">-><div id="o_cr">0</div></div>
          </div>
          <div class="info-entry">
            <div class="info-fixed">暴击伤害比例：<%= equip.getOa().getCdr() %></div>
            <div class="info-lv">-><div id="o_cdr">0</div></div>
          </div>
            <%}%>
          </div>
        </div>
      </div>
    </div>
  </div>

<script>
    let mtA = 0;
    let mtB = 0;
    let mtC = 0;
    let isUpgrade = false;
    const oriM = Number(document.getElementById('preExp').innerHTML)/Number(document.getElementById('preNextExp').innerHTML);
    const preM = oriM > 1 ? 1 : oriM;

    function changeMatNum(id, num){
      showUpgrade();
      if (id === "mtA"){
        mtA += num;
        if (mtA < 0){mtA = 0;}
        if (mtA > ${sessionScope.user.item.materialA}){mtA = ${sessionScope.user.item.materialA};}
        document.getElementById("mtA").innerHTML = mtA;
      }
      else if (id === "mtB"){
        mtB += num;
        if (mtB < 0){mtB = 0;}
        if (mtB > ${sessionScope.user.item.materialB}){mtB = ${sessionScope.user.item.materialB};}
        document.getElementById("mtB").innerHTML = mtB;
      }
      else if (id === "mtC"){
        mtC += num;
        if (mtC < 0){mtC = 0;}
        if (mtC > ${sessionScope.user.item.materialC}){mtC = ${sessionScope.user.item.materialC};}
        document.getElementById("mtC").innerHTML = mtC;
      }
      if(num !== 0) fetchEquip();
    }

    function fetchEquip(){
      fetch("Equip", {
        method:'POST',
        headers: {'Content-Type': 'application/x-www-form-urlencoded'},
        body: 'eid=${requestScope.equip.eid}&isFetch=true&mtA=' + mtA + '&mtB=' + mtB + '&mtC=' + mtC
      })
              .then((res) => res.json())
              .then((data) => {
                // 更新内容
                if (data.isMax === true) {
                  document.getElementById("level").innerHTML = data.equip.level + " MAX";
                }
                else {
                  document.getElementById("level").innerHTML = data.equip.level;
                }
                document.getElementById("nextExp").innerHTML = data.nextExp;
                switch (data.equip.type) {
                  case "WeaponPhysic":
                  case "WeaponMagic":
                  case "WeaponFlame":
                    document.getElementById("exp").innerHTML = data.equip.wa.exp;
                    document.getElementById('atk').innerHTML = data.equip.wa.atk;
                    document.getElementById('acc').innerHTML = data.equip.wa.acc;
                    document.getElementById('cr').innerHTML = data.equip.wa.cr;
                    document.getElementById('cdr').innerHTML = data.equip.wa.cdr;
                    break;
                  case "ArmorHead":
                  case "ArmorChest":
                  case "ArmorLeg":
                  case "ArmorFoot":
                    document.getElementById("exp").innerHTML = data.equip.aa.exp;
                    document.getElementById('hp').innerHTML = data.equip.aa.hp;
                    document.getElementById('def').innerHTML = data.equip.aa.def;
                    document.getElementById('pr').innerHTML = data.equip.aa.pr;
                    document.getElementById('mr').innerHTML = data.equip.aa.mr;
                    document.getElementById('fr').innerHTML = data.equip.aa.fr;
                    document.getElementById('eva').innerHTML = data.equip.aa.eva;
                    break;
                  case "Ornament":
                    document.getElementById("exp").innerHTML = data.equip.oa.exp;
                    document.getElementById('o_hp').innerHTML = data.equip.oa.hp;
                    document.getElementById('o_eva').innerHTML = data.equip.oa.eva;
                    document.getElementById('o_cr').innerHTML = data.equip.oa.cr;
                    document.getElementById('o_cdr').innerHTML = data.equip.oa.cdr;
                }
                if(mtA === 0 && mtB === 0 && mtC === 0){
                  hideUpgrade();
                }
              });
    }

    function showUpgradeBox(){
      // 预览升级状态时点击
      if (isUpgrade) {
        fetch("Equip", {
          method:'POST',
          headers: {'Content-Type': 'application/x-www-form-urlencoded'},
          body: 'eid=${requestScope.equip.eid}&isFetch=false&mtA=' + mtA + '&mtB=' + mtB + '&mtC=' + mtC
        }).then((res) => {
          hideUpgradeBox();
          window.location.reload();
        });

      }
      const box = document.querySelector('.upgrade-box');
      box.classList.remove('hidden');
    }

  const observer = new MutationObserver(function (mutations, observer){
    resizeLevelBar();
  });
  observer.observe(document.getElementById('exp'), { characterData: true, childList: true, subtree: true });
  // 页面大小改变时更新
  window.onresize = resizeLevelBar;
  // 页面初始化时也调用一次
  document.addEventListener("DOMContentLoaded", init);
</script>

</body>
</html>
