package com.example.quizkotlinapp

object QuestionRepository {

    fun getQuestionsByTopic(topic: String): List<Question> {
        return getAllQuestions()
            .filter { it.topic == topic }
            .shuffled()
            .take(10)
    }

    private fun getAllQuestions(): List<Question> {
        return listOf(
            Question(
                id = 1,
                topic = "Kotlin Basics",
                question = "Từ khóa nào dùng để khai báo biến không thay đổi trong Kotlin?",
                options = listOf("var", "val", "let", "final"),
                correctAnswerIndex = 1,
                explanation = "val dùng để khai báo biến chỉ gán một lần."
            ),
            Question(
                id = 2,
                topic = "Kotlin Basics",
                question = "Từ khóa nào dùng để khai báo biến có thể thay đổi?",
                options = listOf("val", "var", "const", "lateinit"),
                correctAnswerIndex = 1,
                explanation = "var cho phép thay đổi giá trị sau khi khai báo."
            ),
            Question(
                id = 3,
                topic = "Kotlin Basics",
                question = "Kiểu dữ liệu nào dùng cho đúng/sai?",
                options = listOf("String", "Boolean", "Int", "Double"),
                correctAnswerIndex = 1,
                explanation = "Boolean chỉ có hai giá trị true hoặc false."
            ),
            Question(
                id = 4,
                topic = "Kotlin Basics",
                question = "Kotlin dùng từ khóa nào để khai báo hàm?",
                options = listOf("function", "fun", "def", "method"),
                correctAnswerIndex = 1,
                explanation = "Kotlin dùng từ khóa fun để khai báo hàm."
            ),
            Question(
                id = 5,
                topic = "Kotlin Basics",
                question = "Toán tử nào dùng để gọi an toàn khi biến có thể null?",
                options = listOf("!!", "?.", "?:", "=="),
                correctAnswerIndex = 1,
                explanation = "?. giúp gọi thuộc tính hoặc hàm khi object không null."
            ),
            Question(
                id = 6,
                topic = "Kotlin Basics",
                question = "Elvis operator trong Kotlin là toán tử nào?",
                options = listOf("?.", "!!", "?:", "::"),
                correctAnswerIndex = 2,
                explanation = "?: dùng để trả về giá trị mặc định khi bên trái là null."
            ),
            Question(
                id = 7,
                topic = "Kotlin Basics",
                question = "data class thường dùng để làm gì?",
                options = listOf(
                    "Tạo dữ liệu/model",
                    "Chạy background service",
                    "Tạo layout",
                    "Gửi notification"
                ),
                correctAnswerIndex = 0,
                explanation = "data class phù hợp để mô tả dữ liệu."
            ),
            Question(
                id = 8,
                topic = "Kotlin Basics",
                question = "List khác MutableList ở điểm nào?",
                options = listOf(
                    "List không sửa trực tiếp được",
                    "List không lưu dữ liệu",
                    "MutableList chỉ đọc được",
                    "Không khác gì"
                ),
                correctAnswerIndex = 0,
                explanation = "List là danh sách chỉ đọc, MutableList có thể thêm/sửa/xóa."
            ),
            Question(
                id = 9,
                topic = "Kotlin Basics",
                question = "Hàm shuffled() dùng để làm gì?",
                options = listOf(
                    "Sắp xếp tăng dần",
                    "Đảo ngẫu nhiên danh sách",
                    "Xóa danh sách",
                    "Lọc dữ liệu"
                ),
                correctAnswerIndex = 1,
                explanation = "shuffled() trả về danh sách đã được xáo trộn."
            ),
            Question(
                id = 10,
                topic = "Kotlin Basics",
                question = "Null safety giúp tránh lỗi nào?",
                options = listOf(
                    "OutOfMemoryError",
                    "NullPointerException",
                    "Syntax Error",
                    "Network Error"
                ),
                correctAnswerIndex = 1,
                explanation = "Null safety giúp giảm nguy cơ NullPointerException."
            ),

            Question(
                id = 11,
                topic = "Android UI",
                question = "Activity trong Android là gì?",
                options = listOf(
                    "Một màn hình giao diện",
                    "Một database",
                    "Một ảnh drawable",
                    "Một file Gradle"
                ),
                correctAnswerIndex = 0,
                explanation = "Activity đại diện cho một màn hình trong ứng dụng Android."
            ),
            Question(
                id = 12,
                topic = "Android UI",
                question = "Intent thường dùng để làm gì?",
                options = listOf(
                    "Chuyển màn hình hoặc truyền dữ liệu",
                    "Lưu ảnh",
                    "Tạo database",
                    "Định dạng text"
                ),
                correctAnswerIndex = 0,
                explanation = "Intent dùng để mở Activity khác hoặc truyền dữ liệu giữa màn hình."
            ),
            Question(
                id = 13,
                topic = "Android UI",
                question = "RecyclerView dùng để làm gì?",
                options = listOf(
                    "Hiển thị danh sách dữ liệu",
                    "Tạo biến Kotlin",
                    "Chạy timer",
                    "Lưu SharedPreferences"
                ),
                correctAnswerIndex = 0,
                explanation = "RecyclerView dùng để hiển thị danh sách hiệu quả."
            ),
            Question(
                id = 14,
                topic = "Android UI",
                question = "Adapter trong RecyclerView có vai trò gì?",
                options = listOf(
                    "Kết nối dữ liệu với giao diện item",
                    "Chạy app",
                    "Tạo database",
                    "Quản lý permission"
                ),
                correctAnswerIndex = 0,
                explanation = "Adapter nhận dữ liệu và bind dữ liệu lên từng item view."
            ),
            Question(
                id = 15,
                topic = "Android UI",
                question = "ConstraintLayout dùng để làm gì?",
                options = listOf(
                    "Tạo bố cục bằng ràng buộc",
                    "Gọi API",
                    "Lưu file",
                    "Tạo package"
                ),
                correctAnswerIndex = 0,
                explanation = "ConstraintLayout giúp căn chỉnh UI bằng constraint."
            ),
            Question(
                id = 16,
                topic = "Android UI",
                question = "SharedPreferences phù hợp để lưu dữ liệu nào?",
                options = listOf(
                    "Dữ liệu nhỏ dạng key-value",
                    "Video lớn",
                    "Database phức tạp",
                    "File APK"
                ),
                correctAnswerIndex = 0,
                explanation = "SharedPreferences phù hợp để lưu dữ liệu nhỏ như high score."
            ),
            Question(
                id = 17,
                topic = "Android UI",
                question = "XML layout dùng để làm gì?",
                options = listOf(
                    "Khai báo giao diện",
                    "Viết API backend",
                    "Tạo Git repo",
                    "Build APK thủ công"
                ),
                correctAnswerIndex = 0,
                explanation = "XML layout dùng để mô tả giao diện Android."
            ),
            Question(
                id = 18,
                topic = "Android UI",
                question = "ViewBinding giúp ích gì?",
                options = listOf(
                    "Truy cập View an toàn hơn",
                    "Tăng tốc mạng",
                    "Tự sinh database",
                    "Tự upload GitHub"
                ),
                correctAnswerIndex = 0,
                explanation = "ViewBinding giúp truy cập view không cần findViewById."
            ),
            Question(
                id = 19,
                topic = "Android UI",
                question = "ProgressBar thường dùng để hiển thị gì?",
                options = listOf(
                    "Tiến trình",
                    "Ảnh đại diện",
                    "Danh sách",
                    "File âm thanh"
                ),
                correctAnswerIndex = 0,
                explanation = "ProgressBar dùng để hiển thị trạng thái tiến trình."
            ),
            Question(
                id = 20,
                topic = "Android UI",
                question = "Toast dùng để làm gì?",
                options = listOf(
                    "Hiển thị thông báo ngắn",
                    "Tạo màn hình mới",
                    "Lưu điểm",
                    "Tạo RecyclerView"
                ),
                correctAnswerIndex = 0,
                explanation = "Toast hiển thị thông báo ngắn trên màn hình."
            )
        )
    }
}