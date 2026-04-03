/**
 */
package fr.se301b.taskset.impl;

import fr.se301b.taskset.Connection;
import fr.se301b.taskset.SchedulingPolicy;
import fr.se301b.taskset.Task;
import fr.se301b.taskset.TaskSet;
import fr.se301b.taskset.TasksetPackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Task Set</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.se301b.taskset.impl.TaskSetImpl#getSchedulingPolicy <em>Scheduling Policy</em>}</li>
 *   <li>{@link fr.se301b.taskset.impl.TaskSetImpl#getOwnedTasks <em>Owned Tasks</em>}</li>
 *   <li>{@link fr.se301b.taskset.impl.TaskSetImpl#getOwnedConnections <em>Owned Connections</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TaskSetImpl extends NamedElementImpl implements TaskSet {
	/**
	 * The default value of the '{@link #getSchedulingPolicy() <em>Scheduling Policy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSchedulingPolicy()
	 * @generated
	 * @ordered
	 */
	protected static final SchedulingPolicy SCHEDULING_POLICY_EDEFAULT = SchedulingPolicy.RMS;

	/**
	 * The cached value of the '{@link #getSchedulingPolicy() <em>Scheduling Policy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSchedulingPolicy()
	 * @generated
	 * @ordered
	 */
	protected SchedulingPolicy schedulingPolicy = SCHEDULING_POLICY_EDEFAULT;

	/**
	 * The cached value of the '{@link #getOwnedTasks() <em>Owned Tasks</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOwnedTasks()
	 * @generated
	 * @ordered
	 */
	protected EList<Task> ownedTasks;

	/**
	 * The cached value of the '{@link #getOwnedConnections() <em>Owned Connections</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOwnedConnections()
	 * @generated
	 * @ordered
	 */
	protected EList<Connection> ownedConnections;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TaskSetImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TasksetPackage.Literals.TASK_SET;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SchedulingPolicy getSchedulingPolicy() {
		return schedulingPolicy;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSchedulingPolicy(SchedulingPolicy newSchedulingPolicy) {
		SchedulingPolicy oldSchedulingPolicy = schedulingPolicy;
		schedulingPolicy = newSchedulingPolicy == null ? SCHEDULING_POLICY_EDEFAULT : newSchedulingPolicy;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TasksetPackage.TASK_SET__SCHEDULING_POLICY,
					oldSchedulingPolicy, schedulingPolicy));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Task> getOwnedTasks() {
		if (ownedTasks == null) {
			ownedTasks = new EObjectContainmentWithInverseEList<Task>(Task.class, this,
					TasksetPackage.TASK_SET__OWNED_TASKS, TasksetPackage.TASK__TASK_SET);
		}
		return ownedTasks;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Connection> getOwnedConnections() {
		if (ownedConnections == null) {
			ownedConnections = new EObjectContainmentWithInverseEList<Connection>(Connection.class, this,
					TasksetPackage.TASK_SET__OWNED_CONNECTIONS, TasksetPackage.CONNECTION__TASK_SET);
		}
		return ownedConnections;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case TasksetPackage.TASK_SET__OWNED_TASKS:
			return ((InternalEList<InternalEObject>) (InternalEList<?>) getOwnedTasks()).basicAdd(otherEnd, msgs);
		case TasksetPackage.TASK_SET__OWNED_CONNECTIONS:
			return ((InternalEList<InternalEObject>) (InternalEList<?>) getOwnedConnections()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case TasksetPackage.TASK_SET__OWNED_TASKS:
			return ((InternalEList<?>) getOwnedTasks()).basicRemove(otherEnd, msgs);
		case TasksetPackage.TASK_SET__OWNED_CONNECTIONS:
			return ((InternalEList<?>) getOwnedConnections()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case TasksetPackage.TASK_SET__SCHEDULING_POLICY:
			return getSchedulingPolicy();
		case TasksetPackage.TASK_SET__OWNED_TASKS:
			return getOwnedTasks();
		case TasksetPackage.TASK_SET__OWNED_CONNECTIONS:
			return getOwnedConnections();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case TasksetPackage.TASK_SET__SCHEDULING_POLICY:
			setSchedulingPolicy((SchedulingPolicy) newValue);
			return;
		case TasksetPackage.TASK_SET__OWNED_TASKS:
			getOwnedTasks().clear();
			getOwnedTasks().addAll((Collection<? extends Task>) newValue);
			return;
		case TasksetPackage.TASK_SET__OWNED_CONNECTIONS:
			getOwnedConnections().clear();
			getOwnedConnections().addAll((Collection<? extends Connection>) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case TasksetPackage.TASK_SET__SCHEDULING_POLICY:
			setSchedulingPolicy(SCHEDULING_POLICY_EDEFAULT);
			return;
		case TasksetPackage.TASK_SET__OWNED_TASKS:
			getOwnedTasks().clear();
			return;
		case TasksetPackage.TASK_SET__OWNED_CONNECTIONS:
			getOwnedConnections().clear();
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case TasksetPackage.TASK_SET__SCHEDULING_POLICY:
			return schedulingPolicy != SCHEDULING_POLICY_EDEFAULT;
		case TasksetPackage.TASK_SET__OWNED_TASKS:
			return ownedTasks != null && !ownedTasks.isEmpty();
		case TasksetPackage.TASK_SET__OWNED_CONNECTIONS:
			return ownedConnections != null && !ownedConnections.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (schedulingPolicy: ");
		result.append(schedulingPolicy);
		result.append(')');
		return result.toString();
	}

} //TaskSetImpl
