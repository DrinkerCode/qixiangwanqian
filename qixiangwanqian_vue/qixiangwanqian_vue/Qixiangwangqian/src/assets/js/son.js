document.getElementById("menuToggle").addEventListener("click", function() {
    this.classList.toggle("active");
  });
$(document).ready(function(){
	$('#nav-li1').mouseenter(function(){
		$('#Daohang-Nav').attr('src','../img/home/气候组菜单栏.png')
	})
	$('#nav-li2').mouseenter(function(){
		$('#Daohang-Nav').attr('src','../img/home/气候组菜单栏-气温.png')
	})
	$('#nav-li3').mouseenter(function(){
		$('#Daohang-Nav').attr('src','../img/home/气候组菜单栏-云量.png')
	})
	$('#nav-li5').mouseenter(function(){
		$('#Daohang-Nav').attr('src','../img/home/气候组菜单栏-降水.png')
	})
	$('#nav-li6').mouseenter(function(){
		$('#Daohang-Nav').attr('src','../img/home/视频页-措施.png')
	})
	
})
	var toggleButton = document.getElementById("menuToggle");
	var Daohang_Nav = document.querySelector("#Daohang-Nav");
	var nav_li1 = document.getElementById("nav-li1");
	var nav_li2 = document.getElementById("nav-li2");
	var nav_li3 = document.getElementById("nav-li3");
	var nav_li4 = document.getElementById("nav-li4");
	var nav_li5 = document.getElementById("nav-li5");
	var nav_li6 = document.getElementById("nav-li6");
	var nav_li = document.getElementsByClassName(".nav-li");
	toggleButton.addEventListener("click", function () {
    var navRight = getComputedStyle(Daohang_Nav).right;

    if (navRight === "0px") {
	  nav_li1.classList.remove("nav-li");
	  nav_li2.classList.remove("nav-li");
	  nav_li3.classList.remove("nav-li");
	  nav_li4.classList.remove("nav-li");
	  nav_li5.classList.remove("nav-li");
	  nav_li6.classList.remove("nav-li");
	  
      Daohang_Nav.style.right = "-350px";
      toggleButton.style.right = "20px";
	  
    } else {
		nav_li1.classList.add("nav-li");
		nav_li2.classList.add("nav-li");
		nav_li3.classList.add("nav-li");
		nav_li4.classList.add("nav-li");
		nav_li5.classList.add("nav-li");
		nav_li6.classList.add("nav-li");
      Daohang_Nav.style.right = "-0";
      toggleButton.style.right = "350px"; // 调整按钮的位置，使其跟随导航栏移动
    }
  });
 