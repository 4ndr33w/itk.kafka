package itk.kafka.orders.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
*
* @version 1.0
* @author 4ndr33w
*/
@Slf4j
@Configuration
public class AsyncConfig {
	
	/**
	 * Пул потоков по рекомендации от коллеги
	 * <a href="https://stackoverflow.com/questions/19528304/how-to-get-the-threadpoolexecutor-to-increase-threads-to-max-before-queueing#24493856">...</a>
	 *
	 * @return Executor
	 */
	@Bean(name = "asyncExecutor")
	public Executor linkedTransferQueueThreadPool() {
		BlockingQueue<Runnable> queue = new LinkedTransferQueue<Runnable>() {
			@Override
			public boolean offer(Runnable e) {
				return tryTransfer(e);
			}
		};
		ThreadFactory threadFactory = getThreadFactory();
		
		ThreadPoolExecutor threadPool = new ThreadPoolExecutor(
				1,
				3,
				60,
				TimeUnit.SECONDS,
				queue,
				threadFactory);
		threadPool.setRejectedExecutionHandler(new RejectedExecutionHandler() {
			@Override
			public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
				try {
					executor.getQueue().put(r);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		});
		
		return threadPool;
	}
	
	private ThreadFactory getThreadFactory() {
		return new ThreadFactory() {
			private final AtomicInteger threadNumber = new AtomicInteger(1);
			
			@Override
			public Thread newThread(Runnable r) {
				Thread thread = new Thread(r);
				thread.setName("async-scheduler-" + threadNumber.getAndIncrement());
				thread.setDaemon(false);

				thread.setUncaughtExceptionHandler((t, e) -> {
					log.error("Uncaught exception in thread {}: {}", t.getName(), e.getMessage(), e);
				});
				
				return thread;
			}
		};
	}
}