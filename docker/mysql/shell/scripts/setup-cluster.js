var dbPass = "${DB_PASSWORD}"
var clusterName = "ftc-project-cluster"

try {
  print('Setting up InnoDB cluster...\n');
  var cluster = dba.createCluster(clusterName);
  print('Adding instances to the cluster.');
  cluster.addInstance({user: 'root', host: 'mysql-server-2', password: dbPass}, {recoveryMethod: 'clone'})
  print('.');
  cluster.addInstance({user: 'root', host: 'mysql-server-3', password: dbPass}, {recoveryMethod: 'clone'})
  print('.\n');
  print('Instances successfully added to the cluster.\n');
  print('InnoDB cluster deployed successfully.\n');
} catch(e) {
  print('\nThe InnoDB cluster could not be created.\n\nError: ' + e.message + '\n');
}
