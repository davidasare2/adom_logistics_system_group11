# TODO: Implement FIFO for Deliveries using MyQueue

## Completed Tasks
- [x] Modified MyLinkedList.find to handle Delivery, Driver, and Vehicle types
- [x] Added find method to MyQueue
- [x] Changed Delivery package to model.Delivery
- [x] Updated imports in FleetManagementSystem, FileManager, and MyLinkedList
- [x] Updated type casts in FleetManagementSystem for drivers.find
- [x] Changed deliveries data structure from MyLinkedList to MyQueue in FleetManagementSystem
- [x] Updated FileManager.loadDeliveries to return MyQueue and use enqueue
- [x] Updated FileManager.saveDeliveries to accept MyQueue
- [x] Changed deliveries.addLast to deliveries.enqueue in FleetManagementSystem

## Remaining Tasks
- [ ] Test the changes by running the application to ensure deliveries are handled in FIFO order
- [ ] Verify that text files are saved and loaded in FIFO order for deliveries
- [ ] Confirm no runtime errors or functionality breaks

## Notes
- Vehicles remain as MyBinarySearchTree (BST) for efficient searching by regNum
- Drivers already use MyQueue (FIFO)
- Deliveries now use MyQueue (FIFO)
