<template> 


    <div>
        <div class="row card-container">
            <div class="col propertyPolicy-card" v-for="propertyPolicy in propertyPolicys" :key="propertyPolicy.propertyPolicyId">
                <div class="propertyPolicy-info">
                
                         <div class="propertyPolicy-image">
                            <img :src="require('@/assets/a01.png')" alt="PropertyPolicy image" class="propertyPolicy-img" />
                        </div>

  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        propertyPolicys: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.propertyPolicy-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.propertyPolicy-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.propertyPolicy-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.propertyPolicy-info {
    margin-top: 0px;
}

.propertyPolicy-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.propertyPolicy-details p {
    margin-top: 0px;
    text-align: left;
}

.propertyPolicy-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.propertyPolicy-image {
	height: 200px;

}

.propertyPolicy-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
