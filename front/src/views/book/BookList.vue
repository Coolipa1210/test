<!-- views/book/BookList.vue -->
<template>
    <div class="book-container">
        <!-- 搜索栏 -->
        <el-card class="search-card">
            <el-form :inline="true" :model="searchForm" class="search-form">
                <el-form-item label="关键词">
                    <el-input v-model="searchForm.keyword" placeholder="书名/作者/出版社" clearable style="width: 200px" />
                </el-form-item>
                <el-form-item label="分类">
                    <el-select v-model="searchForm.category" placeholder="选择分类" clearable style="width: 120px">
                        <el-option v-for="cat in categories" :key="cat" :label="cat" :value="cat" />
                    </el-select>
                </el-form-item>
                <el-form-item label="状态">
                    <el-select v-model="searchForm.status" placeholder="借阅状态" clearable style="width: 100px">
                        <el-option label="可借" value="可借" />
                        <el-option label="已借出" value="已借出" />
                    </el-select>
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" @click="handleSearch">搜索</el-button>
                    <el-button @click="resetSearch">重置</el-button>
                </el-form-item>
            </el-form>
        </el-card>

        <!-- 操作栏 -->
        <el-card class="table-card">
            <template #header>
                <div class="card-header">
                    <span>图书列表</span>
                    <el-button type="primary" @click="handleAdd" v-if="isAdmin">
                        <el-icon><Plus /></el-icon>
                        添加图书
                    </el-button>
                </div>
            </template>

            <!-- 图书表格 -->
            <el-table :data="bookList" v-loading="loading" stripe>
                <el-table-column prop="bookId" label="图书编号" width="100" />
                <el-table-column label="封面" width="80">
                    <template #default="{ row }">
                        <el-image 
                            v-if="row.coverImage" 
                            :src="getCoverUrl(row.coverImage)" 
                            :preview-src-list="[getCoverUrl(row.coverImage)]"
                            fit="cover"
                            style="width: 50px; height: 65px; border-radius: 4px;"
                        />
                        <div v-else class="no-cover">
                            <el-icon><Picture /></el-icon>
                        </div>
                    </template>
                </el-table-column>
                <el-table-column prop="bookName" label="书名" min-width="180" />
                <el-table-column prop="author" label="作者" width="120" />
                <el-table-column prop="publisher" label="出版社" width="150" />
                <el-table-column prop="category" label="分类" width="80" />
                <el-table-column prop="price" label="价格" width="80">
                    <template #default="{ row }">
                        ¥{{ row.price }}
                    </template>
                </el-table-column>
                <el-table-column prop="borrowCount" label="借阅次数" width="90" />
                <el-table-column prop="status" label="状态" width="80">
                    <template #default="{ row }">
                        <el-tag :type="row.isBorrowed ? 'danger' : 'success'">
                            {{ row.isBorrowed ? '已借出' : '可借' }}
                        </el-tag>
                    </template>
                </el-table-column>
                <el-table-column label="操作" width="200" fixed="right">
                    <template #default="{ row }">
                        <el-button type="primary" size="small" @click="handleBorrow(row)" 
                            :disabled="row.isBorrowed">
                            借阅
                        </el-button>
                        <el-button type="warning" size="small" @click="handleEdit(row)" v-if="isAdmin">
                            编辑
                        </el-button>
                        <el-button type="danger" size="small" @click="handleDelete(row)" v-if="isAdmin">
                            删除
                        </el-button>
                    </template>
                </el-table-column>
            </el-table>

            <!-- 分页 -->
            <el-pagination
                v-model:current-page="pagination.page"
                v-model:page-size="pagination.pageSize"
                :page-sizes="[10, 20, 50]"
                :total="pagination.total"
                layout="total, sizes, prev, pager, next"
                @size-change="handleSizeChange"
                @current-change="handlePageChange"
                class="pagination"
            />
        </el-card>

        <!-- 添加/编辑对话框 -->
        <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
            <el-form ref="bookFormRef" :model="bookForm" :rules="bookRules" label-width="80px">
                <el-form-item label="书名" prop="bookName">
                    <el-input v-model="bookForm.bookName" />
                </el-form-item>
                <el-form-item label="作者" prop="author">
                    <el-input v-model="bookForm.author" />
                </el-form-item>
                <el-form-item label="出版社" prop="publisher">
                    <el-input v-model="bookForm.publisher" />
                </el-form-item>
                <el-form-item label="价格" prop="price">
                    <el-input-number v-model="bookForm.price" :min="0" :precision="2" />
                </el-form-item>
                <el-form-item label="分类" prop="category">
                    <el-select v-model="bookForm.category" placeholder="选择分类">
                        <el-option v-for="cat in categories" :key="cat" :label="cat" :value="cat" />
                    </el-select>
                </el-form-item>
                <el-form-item label="入库日期" prop="addDate">
                    <el-date-picker v-model="bookForm.addDate" type="date" value-format="YYYY-MM-DD" />
                </el-form-item>
                <el-form-item label="图书封面">
                    <el-upload
                        class="cover-uploader"
                        :show-file-list="false"
                        :before-upload="beforeCoverUpload"
                        :http-request="handleCoverUpload"
                    >
                        <el-image v-if="bookForm.coverImage" :src="getCoverUrl(bookForm.coverImage)" fit="cover" class="cover-preview" />
                        <div v-else class="cover-placeholder">
                            <el-icon><Plus /></el-icon>
                            <span>上传封面</span>
                        </div>
                    </el-upload>
                    <div class="cover-tip">支持jpg/png格式，最大5MB</div>
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
            </template>
        </el-dialog>

        <!-- 借阅对话框 -->
        <el-dialog v-model="borrowDialogVisible" title="借阅图书" width="400px">
            <p>确定要借阅《{{ currentBook?.bookName }}》吗？</p>
            <p>借阅期限：30天</p>
            <template #footer>
                <el-button @click="borrowDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="confirmBorrow" :loading="borrowLoading">确定借阅</el-button>
            </template>
        </el-dialog>
    </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Picture } from '@element-plus/icons-vue'
import { 
    getBookList, 
    searchBooks, 
    addBook, 
    updateBook, 
    deleteBook, 
    borrowBook,
    getCategories,
    uploadBookCover
} from '@/api'

const BASE_URL = 'http://localhost:80/bookSystem'

const loading = ref(false)
const bookList = ref([])
const categories = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('添加图书')
const submitLoading = ref(false)
const borrowDialogVisible = ref(false)
const borrowLoading = ref(false)
const currentBook = ref(null)
const bookFormRef = ref()

const user = JSON.parse(localStorage.getItem('user') || '{}')
const isAdmin = computed(() => user.userType === 1)

const searchForm = reactive({
    keyword: '',
    category: '',
    status: ''
})

const pagination = reactive({
    page: 1,
    pageSize: 10,
    total: 0
})

const bookForm = reactive({
    bookId: '',
    bookName: '',
    author: '',
    publisher: '',
    price: 0,
    category: '',
    addDate: '',
    coverImage: ''
})

const getCoverUrl = (coverImage) => {
    if (coverImage) {
        return coverImage.startsWith('http') ? coverImage : BASE_URL + coverImage
    }
    return ''
}

const beforeCoverUpload = (file) => {
    const isImage = ['image/jpeg', 'image/png', 'image/jpg'].includes(file.type)
    const isLt5M = file.size / 1024 / 1024 < 5
    if (!isImage) {
        ElMessage.error('封面只能是 JPG/PNG 格式!')
        return false
    }
    if (!isLt5M) {
        ElMessage.error('封面大小不能超过 5MB!')
        return false
    }
    return true
}

const handleCoverUpload = async (options) => {
    try {
        const res = await uploadBookCover(options.file, bookForm.bookId || null)
        if (res.code === 200) {
            bookForm.coverImage = res.data.url
            ElMessage.success('封面上传成功')
        }
    } catch (error) {
        console.error('封面上传失败:', error)
    }
}

const bookRules = {
    bookName: [{ required: true, message: '请输入书名', trigger: 'blur' }],
    author: [{ required: true, message: '请输入作者', trigger: 'blur' }],
    publisher: [{ required: true, message: '请输入出版社', trigger: 'blur' }],
    price: [{ required: true, message: '请输入价格', trigger: 'blur' }],
    category: [{ required: true, message: '请选择分类', trigger: 'change' }]
}

const fetchBooks = async () => {
    loading.value = true
    try {
        const params = {
            page: pagination.page,
            pageSize: pagination.pageSize
        }
        const res = await getBookList(params)
        if (res.code === 200) {
            bookList.value = res.data.books || []
            pagination.total = res.data.total || 0
        }
    } catch (error) {
        console.error('获取图书列表失败:', error)
    } finally {
        loading.value = false
    }
}

const fetchCategories = async () => {
    try {
        const res = await getCategories()
        if (res.code === 200) {
            categories.value = res.data || []
        }
    } catch (error) {
        console.error('获取分类失败:', error)
        categories.value = ['编程', '科幻', '文学', '历史', '科普', '生活']
    }
}

const handleSearch = async () => {
    loading.value = true
    try {
        const params = {}
        if (searchForm.keyword) params.keyword = searchForm.keyword
        if (searchForm.category) params.category = searchForm.category
        if (searchForm.status) params.status = searchForm.status
        
        const res = await searchBooks(params)
        if (res.code === 200) {
            bookList.value = res.data.books || []
            pagination.total = res.data.total || 0
        }
    } catch (error) {
        console.error('搜索失败:', error)
    } finally {
        loading.value = false
    }
}

const resetSearch = () => {
    searchForm.keyword = ''
    searchForm.category = ''
    searchForm.status = ''
    pagination.page = 1
    fetchBooks()
}

const handleAdd = () => {
    dialogTitle.value = '添加图书'
    Object.assign(bookForm, {
        bookId: '',
        bookName: '',
        author: '',
        publisher: '',
        price: 0,
        category: '',
        addDate: new Date().toISOString().split('T')[0],
        coverImage: ''
    })
    dialogVisible.value = true
}

const handleEdit = (row) => {
    dialogTitle.value = '编辑图书'
    Object.assign(bookForm, {
        ...row,
        coverImage: row.coverImage || ''
    })
    dialogVisible.value = true
}

const handleSubmit = async () => {
    if (!bookFormRef.value) return
    const valid = await bookFormRef.value.validate()
    if (!valid) return
    
    submitLoading.value = true
    try {
        const api = bookForm.bookId ? updateBook : addBook
        const res = await api(bookForm)
        if (res.code === 200) {
            ElMessage.success(bookForm.bookId ? '修改成功' : '添加成功')
            dialogVisible.value = false
            fetchBooks()
        }
    } catch (error) {
        console.error('操作失败:', error)
    } finally {
        submitLoading.value = false
    }
}

const handleDelete = (row) => {
    ElMessageBox.confirm(`确定要删除《${row.bookName}》吗？`, '提示', {
        type: 'warning'
    }).then(async () => {
        try {
            const res = await deleteBook(row.bookId)
            if (res.code === 200) {
                ElMessage.success('删除成功')
                fetchBooks()
            }
        } catch (error) {
            console.error('删除失败:', error)
        }
    }).catch(() => {})
}

const handleBorrow = (row) => {
    currentBook.value = row
    borrowDialogVisible.value = true
}

const confirmBorrow = async () => {
    borrowLoading.value = true
    try {
        const res = await borrowBook({
            bookId: currentBook.value.bookId,
            username: user.username
        })
        if (res.code === 200) {
            ElMessage.success('借阅成功')
            borrowDialogVisible.value = false
            fetchBooks()
        }
    } catch (error) {
        console.error('借阅失败:', error)
    } finally {
        borrowLoading.value = false
    }
}

const handleSizeChange = (size) => {
    pagination.pageSize = size
    fetchBooks()
}

const handlePageChange = (page) => {
    pagination.page = page
    fetchBooks()
}

onMounted(() => {
    fetchBooks()
    fetchCategories()
})
</script>

<style scoped>
.book-container {
    padding: 20px;
}

.search-card {
    margin-bottom: 20px;
}

.search-form {
    display: flex;
    flex-wrap: wrap;
}

.card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.pagination {
    margin-top: 20px;
    justify-content: flex-end;
}

.no-cover {
    width: 50px;
    height: 65px;
    background: #f5f7fa;
    border-radius: 4px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: #c0c4cc;
}

.cover-uploader {
    cursor: pointer;
}

.cover-preview {
    width: 100px;
    height: 130px;
    border-radius: 4px;
    border: 1px solid #dcdfe6;
}

.cover-placeholder {
    width: 100px;
    height: 130px;
    border: 1px dashed #dcdfe6;
    border-radius: 4px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    color: #909399;
    font-size: 12px;
}

.cover-placeholder:hover {
    border-color: #409eff;
    color: #409eff;
}

.cover-placeholder .el-icon {
    font-size: 24px;
    margin-bottom: 5px;
}

.cover-tip {
    font-size: 12px;
    color: #909399;
    margin-top: 5px;
}
</style>
