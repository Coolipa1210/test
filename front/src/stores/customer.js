// stores/customer.js
import { defineStore } from "pinia";
import { ref } from "vue";
import { getCustomers, getSearchCustomers, createCustomer ,updateCustomer,deleteCustomer} from "@/api";

export const useCustomerStore = defineStore("customer", () => {
    const customers = ref([]);
    const currentCustomer = ref(null);
    const loading = ref(false);
    const pagination = ref({
        currentPage: 1,
        pageSize: 5,
        total: 0,
    });

    const fetchCustomers = async (params = {}) => {
        try {
            loading.value = true;
            const queryParams = {
                page: pagination.value.currentPage,
                pageSize: pagination.value.pageSize,
                ...params,
            };
            const res = await getCustomers(queryParams);
            customers.value = res.data.list || res.data;
            pagination.value.total = res.data.total || res.data.length;
            return Promise.resolve(res);
        } catch (error) {
            return Promise.reject(error);
        } finally {
            loading.value = false;
        }
    };

    const setPagination = (page, pageSize) => {
        pagination.value.currentPage = page;
        pagination.value.pageSize = pageSize;
    };

    const fetchSearchCustomers = async (params = {}) => {
        try {
            loading.value = true;
            const queryParams = {//封装查询参数 page pageSize,name,cellphone,type
                page: pagination.value.currentPage,
                pageSize: pagination.value.pageSize,
                ...params,
            };
            const res = await getSearchCustomers(queryParams);
            //console.log('res.data.list',res.data.list);
            customers.value = res.data.list || res.data;
            pagination.value.total = res.data.total || res.data.length;

            return Promise.resolve(res);
        } catch (error) {
            return Promise.reject(error);
        } finally {
            loading.value = false;
        }
    };
    const addCustomer = async (customerData) => {
        try {
            const res = await createCustomer(customerData);
            await fetchCustomers();
            return Promise.resolve(res);
        } catch (error) {
            return Promise.reject(error);
        }
    };

    const editCustomer = async (id, customerData) => {
        try {
            const res = await updateCustomer(id, customerData);//pinia中调用api方法
            await fetchCustomers();
            return Promise.resolve(res);
        } catch (error) {
            return Promise.reject(error);
        }
    };
    const removeCustomer = async (id) => {
        try {
            const res = await deleteCustomer(id);
            await fetchCustomers();
            return Promise.resolve(res);
        } catch (error) {
            return Promise.reject(error);
        }
    };
    return {
        customers,
        currentCustomer,
        loading,
        pagination,
        setPagination,
        fetchCustomers,
        fetchSearchCustomers,
        addCustomer,
        editCustomer,
        removeCustomer,
        // fetchCustomer,     
    };
});
