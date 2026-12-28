<template id="activity-profile">
  <app-layout>
    <p v-if="notFound">Sorry, this activity was not found. View <a href="/activities">all activities</a>.</p>
    <div class="card bg-light mb-3" v-if="activity">
      <div class="card-header">{{ activity.description }}</div>
      <div class="card-body">
        <p>Duration: {{ activity.duration }} minutes</p>
        <p>Calories: {{ activity.calories }}</p>
        <p>Started: {{ new Date(activity.started).toLocaleString() }}</p>
        <a :href="`/users/${activity.userId}`">View user</a>
      </div>
    </div>
  </app-layout>
</template>

<script>
app.component("activity-profile", {
  template: "#activity-profile",
  data: () => ({
    activity: null,
    notFound: false,
  }),
  created() {
    const activityId = this.$javalin.pathParams["activity-id"];
    axios.get(`/api/activities/${activityId}`)
        .then(res => this.activity = res.data)
        .catch(() => this.notFound = true);
  }
});
</script>
