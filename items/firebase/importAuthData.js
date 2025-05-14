/**
 * Import local json file to database.
 *
 * @author Wenyu Dai
 */
const admin = require('firebase-admin');
const fs = require('fs');

const serviceAccount = require('./serviceAccountKey.json');

admin.initializeApp({
  credential: admin.credential.cert(serviceAccount)
});

const data = JSON.parse(fs.readFileSync('user_data.json', 'utf8'));

async function importAuthUsers() {
  for (const item of data) {
    try {
      await admin.auth().createUser({
        email: item.username,
        password: item.password.length >= 6 ? item.password : '123456',//at least 6-digits password
        displayName: item.username
      });
      console.log(`Created user: ${item.username}`);
    } catch (error) {
        console.error(`Error creating user ${item.username}:`, error.message);
    }
  }
  console.log('All Authentication users imported.');
}

importAuthUsers().catch(console.error);