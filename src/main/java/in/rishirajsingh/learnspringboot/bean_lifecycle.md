# Spring Bean Lifecycle

---

## The Lifecycle Flow

---

## Phase Breakdown

### 1. Instantiation

The container finds the bean definition (via `@Component` scanning or a `@Bean` method) and initializes the raw Java
object instance using its constructor.

### 2. Populate Properties

Spring injects dependencies into the newly created bean instance (via constructor, setter, or field injection).

### 3. Aware Interfaces Call

If the bean implements any `Aware` interfaces, Spring injects container-level infrastructure metadata:

* `BeanNameAware`: Injects the bean's ID string.
* `BeanFactoryAware`: Injects the managing factory instance.
* `ApplicationContextAware`: Injects the context environment.

### 4. Bean Post-Processor (Pre-Initialization)

The `postProcessBeforeInitialization()` method of any registered `BeanPostProcessor` is executed. This is where Spring
processes annotations like `@Autowired` or proxy setups.

### 5. Initialization Methods

Spring triggers custom bean setup logic in the following sequence:

1. **`@PostConstruct`**: The custom annotation method runs.__
2. **`InitializingBean`**: The `afterPropertiesSet()` method runs.
3. **Custom `init()**`: The custom init method defined on the bean definition runs.

### 6. Bean Post-Processor (Post-Initialization)

The `postProcessAfterInitialization()` method runs. At this point, the bean is wrapped in an AOP proxy (if applicable)
and becomes a fully mature bean.

### 7. Ready for Use

The bean enters the **In Use** phase. It remains cached inside the `ApplicationContext` container to serve application
requests.

### 8. Destruction

When the application context shuts down (e.g., stopping the Spring Boot app), the bean is destroyed in the following
sequence:

1. **`@PreDestroy`**: The custom annotation cleanup method runs.
2. **`DisposableBean`**: The `destroy()` method runs.
3. **Custom `destroy()**`: The custom destroy method defined on the bean definition runs.