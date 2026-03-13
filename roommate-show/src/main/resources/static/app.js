const { createApp, ref, onMounted } = Vue;

createApp({
    setup() {
        const persons = ref([]);
        const loading = ref(true);
        const error = ref('');

        // 获取数据
        const fetchPersons = async () => {
            loading.value = true;
            error.value = '';
            try {
                const response = await axios.get('/api/persons/list');
                persons.value = response.data;
            } catch (err) {
                error.value = '加载失败: ' + err.message;
            } finally {
                loading.value = false;
            }
        };

        // 刷新数据
        const refresh = () => {
            fetchPersons();
        };

        onMounted(() => {
            fetchPersons();
        });

        return {
            persons,
            loading,
            error,
            refresh
        };
    }
}).mount('#app');