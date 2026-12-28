<template id="activity-overview">
  <app-layout>
    <h3>All activities</h3>
    <p v-if="activities.length === 0">No activities yet...</p>
    <div class="list-group list-group-flush">
      <a class="list-group-item list-group-item-action"
         v-for="activity in activities" :key="activity.id"
         :href="`/activities/${activity.id}`">
        {{ activity.description }} for {{ activity.duration }} minutes
      </a>
    </div>
  </app-layout>
</template>

<script>
app.component("activity-overview", {
  template: "#activity-overview",
  data: () => ({
    activities: [],
  }),
  created() {
    axios.get("/api/activities")
        .then(res => this.activities = res.data)
        .catch(error => {
          if (error.response?.status !== 404) alert("Error while fetching activities");
        });
  }
});
</script>
