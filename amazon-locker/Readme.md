# Requirement 
 - Once the order is placed the customer should choose the available nearby location locker and thy cannot choose the compartment they can choose the nearby/convinent locker area which will be all around the world and the system will generate the system code which will be unique ID and it will be assigned to the customer and the  system wills earch for tbe nearby partner to collect teh package and once the partner accepts the order they will get some credentials to open the door locker and the partner will reach to the locker area and then they can sue the credentils to open the lcoker and all the attempts will be record as the logging activity which will do the rate limiting by the hardware signals and also password attempts will also will be tracked to track the brute force attack and once the partner opens the locker they can put the parcel insid the lcoekr and they can close the lcoker and once the locker is closed the status would change by the hardware signal which will say that the package was placed which is out of scope after that we will update the comparrtments locker status which will not opened again by the partner the secret will be expired and the customer will get notified and they can come and collect the parcel wiht the pin code which was provided atmost 3 attempts they can do and the customer will be notified by the attempts after the 3rd attempt the lcoekr will be locked and will nto be opened and the support team should contact the correpsonding customer and move on things which is out of scope as of now and if it isnot colelcted witnin 3 days hte partner willr eceive the notification to collect it back with new secret maybe not the same partner and the partner will send this to somewhere whihc will be handled in person/support which is out of scope 



 # Domain/Entity 

 Order -> this is the abstract one which can have N number of package like socks,shoe etc... which is a single order
 Package -> A single material 
 Customer -> Who will have the associated order bought
 Partner -> This is the person who will handle the orders handling 
 Locker -> This is the one which will be available on throughout the world collection of compartment
 Compartment -> This is the place whete the order will be stored


 # Entities 

 Package
 ----------------

 - id : uuid
 - orderId : uuid
 - lockerId : uuid
 - displayName : string
 - compartmentId : uuid
 - createdAt : DateTime
 - updatedAt : DateTime 
 - packageItems : List<PackageItem>
 - status : enum (CREATED,SHIPPED,COLLECTED,CANCELLED) 
 - qrCodePath : string
 - packageLocation : co-ords
 - comments : string
 - packageSzie : enum (S,M,XS,XXL etc..)

 * create() : void
 * markShipped() : void
 * markCollected() : void
 * markCancelled() : void

 i will implement the builder pattern to create others 



---------------------------------------------------------------------------
PackageSecurity
----------------
 - id : uuid
 - packageId : uuid
 - createdAt : DateTime
 - updatedAt : DateTime
 - customerPassCode : encrypted-text
 - partnerPassCode : encrypted-text
 - isPartnerPasscodeExpire : boolean
 - isCustomerPasscodeExpire : boolean

 * isCustomerPassCodeExpired() : boolean
 * isPartnerPassCodeExpired() : boolean
 * createCustomerPassCode() : void
 * createPArtnerPassCode() : void
 * checkCustomerPassCode(String passcode) : boolean
 * checkPartnerPassCode(String passcode) : boolean

PackageItem
---------------
 - id : uuid
 - name : string
 - quantity : int
 - price : int


--------------------------------------------------------------------------
PackageLockAttempt
-------------
 - id : uuid
 - lockerId : uuid
 - compartmentId : uuid
 - packageId : uuid
 - lastAttemptedAt : DateTime
 - attemptedBy : enum (CUSTOMER,PARTNER)
 - failReason : string
 - isSuccess : boolean
 - message : string

 * logFailAttempt(String log)
 * create() : void

-------------------------------------------------------------------------
PackageShip
-------------
 - id : uuid
 - orderId : uuid
 - packageId : uuid
 - partnerId : uuid
 - collectedAt : DateTime


-----------------------------------------------------------------------  
Partner
----------
 - id : uuid
 - name : string
 - createdAt : DateTime
 - updatedAt : DateTime
 - email : email
 - password : encrypted-text
 - status : enum (ACTIVE,DISABLED,DELETED)
 - packageStatus : enum (AVAILABLE,NOT_AVAILABLE)
 - lastLogin : DateTime
 - address : string


---------------------------------------------------------------------
PartnerGPS
--------------
 - partnerId : uuid
 - coordinates : lat-long
 - lastUpdatedAt : DateTime

----------------------------------------------------------------------
Locker
----------
 - id : uuid
 - createdAt : DateTime
 - updatedAt : DateTime
 - totalCompartments : int
 - availableCompartments : int
 - address : string
 - status : enum (ACTIVE,INACTIVE)
 - lockerLocation : co-ords

----------------------------------------------------------------------
Compartment
--------------
 - id : uuid
 - lockerId : uuid
 - createdAt : DateTime
 - updatedAt : DateTime (Package Expire can be calculated using ths updatedAt date)
 - status : enum (AVAILABLE,BOOKED,LOCKED,NOT_AVAILABLE,EXPIRED)
 - compartmentType : enum (M,S,XS,XX,XXL,XXXL)
 - code : string

okay the flow is the order will be confirmed from teh external service and once the order is confirmed the amazon order service will call our service whihc will send the orderId to us and we will check the customer location and get the nearby location using the locker co-ords and the user cna choose the locker bsaed on the near by diatance or availability and once they confirmed the package locker we will register the package with the lcoker id and the order id and hte compartment will be decided by us based on the size of teh packeg we will ge the accomodable locker compartment which will decided by our system only the locker location the user will choose and and it will look for the nearby patner based on their current location based on the patnerGPS servicw which will frequently update the current GPS or we have to go with the address of the partner i would suggest getting the live GPS to make it more lige and it will scan and it will notify the nearby partners about teh package as of no the salary or the package paument was there in the design and we are not managing the wallet stuffs are payment for the partner and theonce the partner is confirmed the partner passcode will be generated and one entry will be created in teh security and after that the package co-ords will be sent for the tracking of the packege and once the partner goes to the warehouse to collect the packeg they will scan the qrcode to confirm the package which will be attached to hte pakge and the packeg item details will be there in the package and it will register in the packge ship and they can go to the locker location and use the locker passcode to open the locker by the partner and onc ehet partner opens and places the package and once it is closed the hardware will intimiate us and the passcode will get expired for the partner and based on the external customer servicw we will get the customer notification and we will make the API call to send notification with the passcode and the customer can come and collect the package 


# lifecycle

package created -> once the partner collects -> shipped -> cancelling can be done before shipping 



java-lld-project/
│
├── src/
│   ├── main/
│   │   └── java/com/company/project/
│   │       │
│   │       ├── domain/
│   │       │   ├── entity/
│   │       │   ├── enums/
│   │       │   ├── valueobject/
│   │       │   ├── repository/
│   │       │   ├── service/
│   │       │   └── exception/
│   │       │
│   │       ├── application/
│   │       │   ├── service/
│   │       │   ├── dto/
│   │       │   └── mapper/
│   │       │
│   │       ├── infrastructure/
│   │       │   ├── persistence/
│   │       │   │   ├── entity/
│   │       │   │   ├── repository/
│   │       │   │   └── mapper/
│   │       │   │
│   │       │   ├── notification/
│   │       │   ├── external/
│   │       │   └── config/
│   │       │
│   │       └── presentation/
│   │           └── controller/
│   │
│   └── test/
│       └── java/com/company/project/
│           ├── domain/
│           ├── application/
│           └── infrastructure/
│
└── pom.xml
