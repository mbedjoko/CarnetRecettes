document.addEventListener("DOMContentLoaded", function () {

  var ul = document.querySelector(".right-column ul");
  if (!ul) return;

  var lis = ul.querySelectorAll("li");
  if (lis.length === 0) return;

  var cardContainer = document.createElement("div");
  cardContainer.id = "recipe-list";

  for (var i = 0; i < lis.length; i++) {
    var li = lis[i];

    var card = document.createElement("div");
    card.className = "recipe";

    // 🔥 on garde TOUT ce que JSP a généré
    card.innerHTML = li.innerHTML;

    cardContainer.appendChild(card);
  }

  ul.parentNode.replaceChild(cardContainer, ul);
});
