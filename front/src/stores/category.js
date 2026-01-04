import { defineStore } from "pinia";   //引入defineStore
import {
    getCategories,
    getCategoriesPage,
    getSearchCategoriesPage,
    getCategoryById,
    createCategory,
    updateCategory,
    deleteCategory,
    getCategoriesByParentId,
    getCategoriesByLevel,
} from "@/api/index.js";

export const useCategoryStore = defineStore("category", {
    state: () => ({
        categories: [],
        currentCategory: null,
        pagination: {
            pageNum: 1,
            pageSize: 5,
            total: 0,
            pages: 0,
        },
        loading: false,
        searchForm: {
            name: "",
            level: null,
        },
    }),

    actions: {
        // 获取所有分类
        async fetchCategories() {
            //debugger;
            this.loading = true;
            try {
                const response = await getCategories();
                if (response.code === 0) {
                    this.categories = response.data || [];
                }
                return response;
            } catch (error) {
                console.error("获取分类列表失败:", error);
                throw error;
            } finally {
                this.loading = false;
            }
        },

        // 分页获取分类
        async fetchCategoriesPage(params = {}) {
            //debugger;
            this.loading = true;
            try {
                const response = await getCategoriesPage({
                    pageNum: this.pagination.pageNum,
                    pageSize: this.pagination.pageSize,
                    ...params,
                });
                if (response.code === 0) {
                    this.categories = response.data?.list || [];
                    this.pagination.total = response.data?.total || 0;
                    this.pagination.pages = response.data?.pages || 0;
                }
                return response;
            } catch (error) {
                console.error("获取分类分页失败:", error);
                throw error;
            } finally {
                this.loading = false;
            }
        },

        // 条件分页查询
        async fetchSearchCategoriesPage(params = {}) {
            this.loading = true;
            //debugger;
            try {
                const requestParams = {
                    pageNum: this.pagination.pageNum,
                    pageSize: this.pagination.pageSize,
                    name: this.searchForm.name,
                    level: this.searchForm.level,
                    ...params,
                };
                console.log("请求参数:", requestParams); // 调试信息
                const response = await getSearchCategoriesPage(requestParams); // 使用请求参数
                console.log("响应数据:", response); // 调试信息
                //debugger;
                if (response.code === 0) {
                    this.categories = response.data.list;
                    this.pagination.total = response.data.total;
                    this.pagination.pages = response.data.pages;
                }
                return response;
            } catch (error) {
                console.error("获取分类分页失败:", error);
                throw error;
            } finally {
                this.loading = false;
            }
        },
        // 根据ID获取分类
        async fetchCategoryById(id) {
            this.loading = true;
            try {
                const response = await getCategoryById(id);
                if (response.code === 0) {
                    this.currentCategory = response.data;
                }
                return response;
            } catch (error) {
                console.error("获取分类详情失败:", error);
                throw error;
            } finally {
                this.loading = false;
            }
        },

        // 新增分类
        async addCategory(categoryData) {
            console.log("2-categoryData:");
            //console.log("2-categoryData:",categoryData)
            for (let pair of categoryData.entries()) {
                console.log(pair[0] + ": " + pair[1]);
            }
            this.loading = true;
            try {
                const response = await createCategory(categoryData);
                return response;
            } catch (error) {
                console.error("新增分类失败:", error);
                throw error;
            } finally {
                this.loading = false;
            }
        },

        // 更新分类
        async updateCategory(categoryData) {
            this.loading = true;
            try {
                const response = await updateCategory(categoryData);
                return response;
            } catch (error) {
                console.error("更新分类失败:", error);
                throw error;
            } finally {
                this.loading = false;
            }
        },

        // 删除分类
        async removeCategory(id) {
            this.loading = true;
            try {
                const response = await deleteCategory(id);
                return response;
            } catch (error) {
                console.error("删除分类失败:", error);
                throw error;
            } finally {
                this.loading = false;
            }
        },

        // 根据父ID获取分类
        async fetchCategoriesByParentId(parentId) {
            try {
                const response = await getCategoriesByParentId(parentId);
                return response;
            } catch (error) {
                console.error("根据父ID获取分类失败:", error);
                throw error;
            }
        },

        // 根据层级获取分类
        async fetchCategoriesByLevel(level) {
            try {
                const response = await getCategoriesByLevel(level);
                return response;
            } catch (error) {
                console.error("根据层级获取分类失败:", error);
                throw error;
            }
        },

        // 更新分页参数
        updatePagination(pagination) {
            this.pagination = { ...this.pagination, ...pagination };
        },

        // 更新搜索条件
        updateSearchForm(searchForm) {
            this.searchForm = { ...this.searchForm, ...searchForm };
        },

        // 重置搜索条件
        resetSearchForm() {
            this.searchForm = {
                name: "",
                level: null,
            };
        },

        // 重置当前分类
        resetCurrentCategory() {
            this.currentCategory = null;
        },
    },

    getters: {
        // 获取一级分类（父ID为0）
        rootCategories: (state) => {
            return state.categories.filter((category) => category.parentId === 0);
        },

        // 获取分类选项（用于下拉选择）
        categoryOptions: (state) => {
            const options = [];

            const addOption = (category, level = 0) => {
                const prefix = "—".repeat(level);
                options.push({
                    value: category.id,
                    label: prefix + category.name,
                    level: category.level,
                    parentId: category.parentId,
                });

                // 查找子分类
                state.categories
                    .filter((child) => child.parentId === category.id)
                    .forEach((child) => addOption(child, level + 1));
            };

            // 从一级分类开始
            state.categories
                .filter((category) => category.parentId === 0)
                .forEach((category) => addOption(category));

            return options;
        },

        // 获取树形数据（用于级联选择器）
        categoryTree: (state) => {
            const buildTree = (parentId = 0) => {
                return state.categories
                    .filter((category) => category.parentId === parentId)
                    .map((category) => ({
                        value: category.id,
                        label: category.name,
                        children: buildTree(category.id),
                    }));
            };
            return buildTree();
        },
    },
});
