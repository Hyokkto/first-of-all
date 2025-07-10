import nprogress from "nprogress"

// 消息提示
export function showMessage(message = '提示内容', type = 'success', customClass = '') {
    return ElMessage({
        type: type,
        message,
        customClass,
    })
}

//显示页面加载Loading
export function showPageLoading(){
    nprogress.start()
}

//隐藏页面加载Loading
export function hidePageLoading(){
    nprogress.done()
}
