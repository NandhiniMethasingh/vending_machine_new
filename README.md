# Environment Commands:
1. Development Environment (Default - Console Logs Enabled)

## Run development server
npm start
# or
ng serve
# Build for development
ng build --configuration=development
2. Production Environment (Console Logs Disabled)
bash
# Run production server
ng serve --configuration=production
# Build for production
ng build --configuration=production
3. Testing Environment (Console Logs Enabled)
bash
# Run testing server
ng serve --configuration=testing
# Build for testing
ng build --configuration=testing
# Run unit tests
ng test