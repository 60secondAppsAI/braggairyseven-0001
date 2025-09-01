<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <propertyPolicy-table
            v-if="propertyPolicys && propertyPolicys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:propertyPolicys="propertyPolicys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-property-policys="getAllPropertyPolicys"
             >

            </propertyPolicy-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PropertyPolicyTable from "@/components/PropertyPolicyTable";
import PropertyPolicyService from "../services/PropertyPolicyService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PropertyPolicyTable,
  },
  data() {
    return {
      propertyPolicys: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllPropertyPolicys(sortBy='propertyPolicyId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PropertyPolicyService.getAllPropertyPolicys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.propertyPolicys.length) {
					this.propertyPolicys = response.data.propertyPolicys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching propertyPolicys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching propertyPolicy details:", error);
      }
    },
  },
  mounted() {
    this.getAllPropertyPolicys();
  },
  created() {
    this.$root.$on('searchQueryForPropertyPolicysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPropertyPolicys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPropertyPolicys('propertyPolicyId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
