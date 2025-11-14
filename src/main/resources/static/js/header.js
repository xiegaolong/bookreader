// 设置图标悬停显示下拉菜单
document.addEventListener('DOMContentLoaded', function () {
    const settingsIcon = document.getElementById('settingsIcon');
    const dropdownMenu = document.getElementById('dropdownMenu');
    let hideTimeout;

    settingsIcon.addEventListener('mouseenter', function () {
        clearTimeout(hideTimeout);
        dropdownMenu.style.display = 'block';
    });

    settingsIcon.addEventListener('mouseleave', function () {
        // 延迟隐藏，以便用户可以移动到菜单上
        hideTimeout = setTimeout(function () {
            if (!dropdownMenu.matches(':hover')) {
                dropdownMenu.style.display = 'none';
            }
        }, 200);
    });

    dropdownMenu.addEventListener('mouseenter', function () {
        clearTimeout(hideTimeout);
        dropdownMenu.style.display = 'block';
    });

    dropdownMenu.addEventListener('mouseleave', function () {
        dropdownMenu.style.display = 'none';
    });

    // 点击页面其他地方隐藏菜单
    document.addEventListener('click', function (event) {
        if (!settingsIcon.contains(event.target) && !dropdownMenu.contains(event.target)) {
            dropdownMenu.style.display = 'none';
        }
    });
});

// 设置功能函数
function setBackgroundSetting() {
    alert('背景设置功能');
    // 这里可以添加实际的背景设置功能
    const dropdownMenu = document.getElementById('dropdownMenu');
    dropdownMenu.style.display = 'none';
}

function setFontSetting() {
    alert('字体设置功能');
    // 这里可以添加实际的字体设置功能
    const dropdownMenu = document.getElementById('dropdownMenu');
    dropdownMenu.style.display = 'none';
}

function viewMode(){
    var menu = document.getElementById('menuId')
    if(menu){
        var menuId = document.getElementById('menuId').value
        window.location.href = '/view/' + menuId+".md";
    }else{
        window.location.href = '/';
    }
}

function editMode(){
    var menuId = document.getElementById('menuId').value

    window.location.href = '/edit/' + menuId+".md";
}
