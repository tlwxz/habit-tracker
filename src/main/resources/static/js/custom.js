// 通用：文件上传即时预览
function previewImage(input, previewId) {
    if (input.files && input.files[0]) {
        const reader = new FileReader();
        reader.onload = function (e) {
            $(previewId).attr('src', e.target.result).removeClass('d-none');
        };
        reader.readAsDataURL(input.files[0]);
    }
}

// 页面加载完成后
$(function () {
    // 工具提示初始化
    $('[data-toggle="tooltip"]').tooltip();

    // 图片上传控件绑定
    $('input[type=file][data-preview]').on('change', function () {
        const previewId = $(this).data('preview');
        previewImage(this, previewId);
    });

    // 确认删除对话框
    $('.btn-delete').on('click', function (e) {
        if (!confirm('确定要删除吗？操作不可恢复！')) {
            e.preventDefault();
        }
    });
});